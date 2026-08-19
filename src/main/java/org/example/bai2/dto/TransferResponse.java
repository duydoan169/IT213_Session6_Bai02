package org.example.bai2.dto;

import com.fasterxml.jackson.annotation.JsonClassDescription;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyDescription;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * DTO đại diện cho kết quả xử lý giao dịch chuyển tiền từ Core Banking.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonClassDescription("Kết quả phản hồi của giao dịch chuyển khoản Core Banking")
public class TransferResponse {

    public enum Status {
        SUCCESS,
        FAILED
    }

    @JsonProperty("transactionId")
    @JsonPropertyDescription("Mã giao dịch duy nhất do Core Banking tạo ra")
    private String transactionId;

    @JsonProperty("status")
    @JsonPropertyDescription("Trạng thái giao dịch: SUCCESS (Thành công) hoặc FAILED (Thất bại)")
    private Status status;

    @JsonProperty("message")
    @JsonPropertyDescription("Thông báo chi tiết về kết quả xử lý giao dịch")
    private String message;

    @JsonProperty("sourceAccount")
    @JsonPropertyDescription("Số tài khoản nguồn")
    private String sourceAccount;

    @JsonProperty("destinationAccount")
    @JsonPropertyDescription("Số tài khoản thụ hưởng")
    private String destinationAccount;

    @JsonProperty("amount")
    @JsonPropertyDescription("Số tiền đã thực hiện chuyển")
    private BigDecimal amount;

    @JsonProperty("remainingBalance")
    @JsonPropertyDescription("Số dư khả dụng còn lại của tài khoản nguồn sau giao dịch")
    private BigDecimal remainingBalance;

    @JsonProperty("timestamp")
    @JsonPropertyDescription("Thời điểm thực hiện giao dịch")
    private LocalDateTime timestamp;
}
