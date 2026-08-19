package org.example.bai2.config;

import lombok.extern.slf4j.Slf4j;
import org.example.bai2.dto.TransferRequest;
import org.example.bai2.dto.TransferResponse;
import org.example.bai2.service.CoreBankingService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Description;

import java.util.function.Function;

/**
 * Cấu hình đăng ký Spring AI Tool (Function Bean).
 * Bean này được Spring AI tự động quét và cung cấp metadata cho LLM (OpenAI, Anthropic, v.v.)
 * để gọi khi người dùng có nhu cầu chuyển khoản ngân hàng.
 */
@Slf4j
@Configuration
public class BankTransferToolConfig {

    /**
     * Khai báo Java Bean thực thi interface java.util.function.Function<TransferRequest, TransferResponse>.
     * Bean này đóng vai trò là Tool 'bankTransferTool' trong hệ sinh thái Spring AI.
     *
     * @param coreBankingService dịch vụ xử lý nghiệp vụ ngân hàng lõi
     * @return Function nhận TransferRequest và trả về TransferResponse
     */
    @Bean(name = "bankTransferTool")
    @Description("Thực hiện chuyển khoản ngân hàng từ tài khoản nguồn sang tài khoản thụ hưởng qua Core Banking. " +
            "Tự động kiểm tra số dư khả dụng, trừ tiền và sinh mã giao dịch nếu hợp lệ; " +
            "hoặc từ chối giao dịch nếu không đủ số dư.")
    public Function<TransferRequest, TransferResponse> bankTransferTool(CoreBankingService coreBankingService) {
        log.info("[SpringAI-Tool] Đang khởi tạo và đăng ký Function Bean: 'bankTransferTool'");
        return request -> {
            log.info("[SpringAI-Tool] 'bankTransferTool' được kích hoạt thực thi với tham số đầu vào: {}", request);
            TransferResponse response = coreBankingService.processTransfer(request);
            log.info("[SpringAI-Tool] 'bankTransferTool' trả về kết quả: {}", response);
            return response;
        };
    }
}
