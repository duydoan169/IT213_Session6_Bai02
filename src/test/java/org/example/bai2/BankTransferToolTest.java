package org.example.bai2;

import org.example.bai2.dto.TransferRequest;
import org.example.bai2.dto.TransferResponse;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.ApplicationContext;

import java.math.BigDecimal;
import java.util.function.Function;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class BankTransferToolTest {

    @Autowired
    private ApplicationContext applicationContext;

    @Autowired
    private Function<TransferRequest, TransferResponse> bankTransferTool;

    @Test
    @DisplayName("Kiểm tra Spring Context chứa Function Bean bankTransferTool")
    void testBeanRegistration() {
        assertTrue(applicationContext.containsBean("bankTransferTool"), "Spring context phải đăng ký bean 'bankTransferTool'");
        assertNotNull(bankTransferTool, "bankTransferTool bean phải được inject thành công");
    }

    @Test
    @DisplayName("Kiểm tra chuyển tiền thành công khi số dư hợp lệ")
    void testTransferSuccess() {
        TransferRequest request = TransferRequest.builder()
                .sourceAccount("19036789999")
                .destinationAccount("0987654321")
                .recipientBank("MBBank")
                .recipientName("NGUYEN VAN A")
                .amount(new BigDecimal("1000000"))
                .note("Test chuyen tien thanh cong")
                .build();

        TransferResponse response = bankTransferTool.apply(request);

        assertNotNull(response);
        assertEquals(TransferResponse.Status.SUCCESS, response.getStatus());
        assertNotNull(response.getTransactionId());
        assertTrue(response.getTransactionId().startsWith("TXN"));
        assertNotNull(response.getRemainingBalance());
        assertNotNull(response.getMessage());
    }

    @Test
    @DisplayName("Kiểm tra chuyển tiền thất bại khi số tiền vượt quá số dư")
    void testTransferInsufficientFunds() {
        TransferRequest request = TransferRequest.builder()
                .sourceAccount("19036789999")
                .destinationAccount("0123456789")
                .recipientBank("Vietcombank")
                .recipientName("TRAN THI B")
                .amount(new BigDecimal("999999999"))
                .note("Test vuot qua so du")
                .build();

        TransferResponse response = bankTransferTool.apply(request);

        assertNotNull(response);
        assertEquals(TransferResponse.Status.FAILED, response.getStatus());
        assertNull(response.getTransactionId());
        assertTrue(response.getMessage().contains("không đủ"));
    }

    @Test
    @DisplayName("Kiểm tra chuyển tiền thất bại khi số tiền không hợp lệ (<= 0)")
    void testTransferInvalidAmount() {
        TransferRequest request = TransferRequest.builder()
                .sourceAccount("19036789999")
                .destinationAccount("0123456789")
                .recipientBank("Techcombank")
                .amount(new BigDecimal("-50000"))
                .note("Test so tien am")
                .build();

        TransferResponse response = bankTransferTool.apply(request);

        assertNotNull(response);
        assertEquals(TransferResponse.Status.FAILED, response.getStatus());
        assertTrue(response.getMessage().contains("phải lớn hơn 0"));
    }
}
