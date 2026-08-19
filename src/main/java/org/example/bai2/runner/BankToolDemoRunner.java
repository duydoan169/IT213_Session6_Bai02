package org.example.bai2.runner;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.bai2.dto.TransferRequest;
import org.example.bai2.dto.TransferResponse;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Description;
import org.springframework.stereotype.Component;

import java.lang.reflect.Method;
import java.math.BigDecimal;
import java.util.function.Function;

/**
 * Runner chạy tự động khi ứng dụng khởi động để minh chứng:
 * 1. Spring Context đã đăng ký thành công Bean Function 'bankTransferTool' kèm Description metadata.
 * 2. Thực thi thử nghiệm các kịch bản chuyển tiền thành công và thất bại.
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class BankToolDemoRunner implements CommandLineRunner {

    private final ApplicationContext applicationContext;
    private final Function<TransferRequest, TransferResponse> bankTransferTool;

    @Override
    public void run(String... args) throws Exception {
        log.info("================================================================================");
        log.info("                 KIỂM TRA & XÁC THỰC SPRING AI FUNCTION BEAN                   ");
        log.info("================================================================================");

        // 1. Kiểm tra sự tồn tại của Bean trong Spring Context
        boolean containsBean = applicationContext.containsBean("bankTransferTool");
        log.info(">> [1] Kiểm tra đăng ký Bean trong Spring Context:");
        log.info("   + Tên Bean: 'bankTransferTool'");
        log.info("   + Tồn tại trong Context: {}", containsBean);

        if (containsBean) {
            Object beanInstance = applicationContext.getBean("bankTransferTool");
            log.info("   + Kiểu dữ liệu Bean: {}", beanInstance.getClass().getName());

            // Lấy metadata description từ @Description trên phương thức cấu hình
            try {
                Class<?> configClass = Class.forName("org.example.bai2.config.BankTransferToolConfig");
                for (Method method : configClass.getDeclaredMethods()) {
                    if (method.isAnnotationPresent(Description.class) && method.getName().equals("bankTransferTool")) {
                        Description desc = method.getAnnotation(Description.class);
                        log.info("   + Metadata @Description (Cung cấp cho LLM):");
                        log.info("     \"{}\"", desc.value());
                    }
                }
            } catch (Exception e) {
                log.warn("   + Không thể đọc metadata reflection: {}", e.getMessage());
            }
        }

        log.info("--------------------------------------------------------------------------------");
        log.info(">> [2] Chạy thử nghiệm Function Tool với các kịch bản thực tế:");
        log.info("--------------------------------------------------------------------------------");

        // Kịch bản 1: Chuyển khoản thành công (Số dư ban đầu: 50.000.000 VND -> Chuyển: 5.000.000 VND)
        log.info("[TEST CASE 1] Chuyển khoản HỢP LỆ & ĐỦ SỐ DƯ (Chuyển 5.000.000 VND)");
        TransferRequest reqSuccess = TransferRequest.builder()
                .sourceAccount("19036789999")
                .destinationAccount("0987654321")
                .recipientBank("MBBank")
                .recipientName("NGUYEN VAN A")
                .amount(new BigDecimal("5000000"))
                .note("Thanh toan tien thue nha thang 8/2026")
                .build();

        TransferResponse resSuccess = bankTransferTool.apply(reqSuccess);
        log.info("=> Kết quả Test Case 1:");
        log.info("   Trạng thái: {}", resSuccess.getStatus());
        log.info("   Mã GD: {}", resSuccess.getTransactionId());
        log.info("   Thông báo: {}", resSuccess.getMessage());
        log.info("   Số dư còn lại: {} VND", resSuccess.getRemainingBalance());
        log.info("--------------------------------------------------------------------------------");

        // Kịch bản 2: Chuyển khoản thất bại do vượt quá số dư (Số dư còn 45.000.000 VND -> Chuyển 100.000.000 VND)
        log.info("[TEST CASE 2] Chuyển khoản VƯỢT QUÁ SỐ DƯ (Chuyển 100.000.000 VND)");
        TransferRequest reqOverBalance = TransferRequest.builder()
                .sourceAccount("19036789999")
                .destinationAccount("0123456789")
                .recipientBank("Vietcombank")
                .recipientName("TRAN THI B")
                .amount(new BigDecimal("100000000"))
                .note("Mua xe may moi")
                .build();

        TransferResponse resOverBalance = bankTransferTool.apply(reqOverBalance);
        log.info("=> Kết quả Test Case 2:");
        log.info("   Trạng thái: {}", resOverBalance.getStatus());
        log.info("   Mã GD: {}", resOverBalance.getTransactionId());
        log.info("   Thông báo: {}", resOverBalance.getMessage());
        log.info("   Số dư khả dụng: {} VND", resOverBalance.getRemainingBalance());
        log.info("--------------------------------------------------------------------------------");

        // Kịch bản 3: Chuyển khoản thất bại do số tiền không hợp lệ (<= 0)
        log.info("[TEST CASE 3] Chuyển khoản với SỐ TIỀN KHÔNG HỢP LỆ (0 VND)");
        TransferRequest reqInvalidAmount = TransferRequest.builder()
                .sourceAccount("19036789999")
                .destinationAccount("0999888777")
                .recipientBank("Techcombank")
                .recipientName("LE VAN C")
                .amount(BigDecimal.ZERO)
                .note("Test giao dịch lỗi")
                .build();

        TransferResponse resInvalidAmount = bankTransferTool.apply(reqInvalidAmount);
        log.info("=> Kết quả Test Case 3:");
        log.info("   Trạng thái: {}", resInvalidAmount.getStatus());
        log.info("   Thông báo: {}", resInvalidAmount.getMessage());
        log.info("================================================================================");
    }
}
