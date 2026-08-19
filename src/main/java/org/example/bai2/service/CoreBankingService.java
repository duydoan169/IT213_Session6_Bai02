package org.example.bai2.service;

import lombok.extern.slf4j.Slf4j;
import org.example.bai2.dto.TransferRequest;
import org.example.bai2.dto.TransferResponse;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.text.NumberFormat;
import java.time.LocalDateTime;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Dịch vụ giả lập hệ thống Core Banking xử lý kiểm tra số dư và chuyển khoản.
 */
@Slf4j
@Service
public class CoreBankingService {

    // Giả lập lưu trữ số dư tài khoản trong bộ nhớ (In-memory account balances)
    private final Map<String, BigDecimal> accountBalances = new ConcurrentHashMap<>();

    // Số dư mặc định khởi tạo cho tài khoản nguồn giả lập (50,000,000 VND)
    private static final BigDecimal DEFAULT_INITIAL_BALANCE = new BigDecimal("50000000");
    private static final String DEFAULT_SOURCE_ACCOUNT = "19036789999";

    public CoreBankingService() {
        // Khởi tạo tài khoản mẫu
        accountBalances.put(DEFAULT_SOURCE_ACCOUNT, DEFAULT_INITIAL_BALANCE);
        accountBalances.put("VND123456789", new BigDecimal("20000000"));
        log.info("[CoreBanking] Khởi tạo tài khoản mặc định '{}' với số dư: {} VND",
                DEFAULT_SOURCE_ACCOUNT, formatCurrency(DEFAULT_INITIAL_BALANCE));
    }

    /**
     * Lấy số dư hiện tại của tài khoản
     */
    public synchronized BigDecimal getBalance(String accountNumber) {
        return accountBalances.computeIfAbsent(accountNumber, k -> DEFAULT_INITIAL_BALANCE);
    }

    /**
     * Xử lý nghiệp vụ chuyển tiền Core Banking
     */
    public synchronized TransferResponse processTransfer(TransferRequest request) {
        log.info("[CoreBanking] Nhận yêu cầu giao dịch chuyển khoản:");
        log.info("  - Tài khoản nguồn: {}", request.getSourceAccount());
        log.info("  - Tài khoản thụ hưởng: {} ({})", request.getDestinationAccount(), request.getRecipientBank());
        log.info("  - Người nhận: {}", request.getRecipientName());
        log.info("  - Số tiền: {} VND", request.getAmount() != null ? formatCurrency(request.getAmount()) : "0");
        log.info("  - Nội dung: {}", request.getNote());

        LocalDateTime now = LocalDateTime.now();

        // 1. Kiểm tra tính hợp lệ của số tiền
        if (request.getAmount() == null || request.getAmount().compareTo(BigDecimal.ZERO) <= 0) {
            log.warn("[CoreBanking] Giao dịch thất bại: Số tiền chuyển không hợp lệ ({})", request.getAmount());
            return TransferResponse.builder()
                    .status(TransferResponse.Status.FAILED)
                    .message("Giao dịch thất bại: Số tiền chuyển phải lớn hơn 0.")
                    .sourceAccount(request.getSourceAccount())
                    .destinationAccount(request.getDestinationAccount())
                    .amount(request.getAmount())
                    .remainingBalance(getBalance(request.getSourceAccount()))
                    .timestamp(now)
                    .build();
        }

        String sourceAcc = (request.getSourceAccount() != null && !request.getSourceAccount().isBlank())
                ? request.getSourceAccount()
                : DEFAULT_SOURCE_ACCOUNT;

        BigDecimal currentBalance = getBalance(sourceAcc);

        // 2. Kiểm tra số dư tài khoản nguồn
        if (currentBalance.compareTo(request.getAmount()) < 0) {
            log.warn("[CoreBanking] Giao dịch thất bại: Tài khoản '{}' không đủ số dư. Hiện có: {} VND, Yêu cầu: {} VND",
                    sourceAcc, formatCurrency(currentBalance), formatCurrency(request.getAmount()));

            return TransferResponse.builder()
                    .status(TransferResponse.Status.FAILED)
                    .message(String.format("Giao dịch thất bại: Số dư tài khoản không đủ. Số dư khả dụng: %s VND, Số tiền cần chuyển: %s VND.",
                            formatCurrency(currentBalance), formatCurrency(request.getAmount())))
                    .sourceAccount(sourceAcc)
                    .destinationAccount(request.getDestinationAccount())
                    .amount(request.getAmount())
                    .remainingBalance(currentBalance)
                    .timestamp(now)
                    .build();
        }

        // 3. Đủ tiền -> Thực hiện trừ tiền & sinh mã giao dịch ngẫu nhiên
        BigDecimal newBalance = currentBalance.subtract(request.getAmount());
        accountBalances.put(sourceAcc, newBalance);

        String transactionId = "TXN" + UUID.randomUUID().toString().replace("-", "").substring(0, 10).toUpperCase();

        log.info("[CoreBanking] Giao dịch THÀNH CÔNG! Mã GD: {}, Số dư mới: {} VND",
                transactionId, formatCurrency(newBalance));

        return TransferResponse.builder()
                .transactionId(transactionId)
                .status(TransferResponse.Status.SUCCESS)
                .message(String.format("Chuyển khoản thành công %s VND đến tài khoản %s (%s). Số dư còn lại: %s VND.",
                        formatCurrency(request.getAmount()),
                        request.getDestinationAccount(),
                        request.getRecipientBank() != null ? request.getRecipientBank() : "N/A",
                        formatCurrency(newBalance)))
                .sourceAccount(sourceAcc)
                .destinationAccount(request.getDestinationAccount())
                .amount(request.getAmount())
                .remainingBalance(newBalance)
                .timestamp(now)
                .build();
    }

    private String formatCurrency(BigDecimal amount) {
        if (amount == null) return "0";
        NumberFormat formatter = NumberFormat.getInstance(new Locale("vi", "VN"));
        return formatter.format(amount);
    }
}
