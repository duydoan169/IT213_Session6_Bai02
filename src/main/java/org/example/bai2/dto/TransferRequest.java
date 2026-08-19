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

/**
 * DTO đại diện cho yêu cầu chuyển tiền từ người dùng hoặc LLM.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonClassDescription("Yêu cầu chuyển khoản ngân hàng qua Core Banking")
public class TransferRequest {

    @JsonProperty(value = "sourceAccount", required = true)
    @JsonPropertyDescription("Số tài khoản nguồn thực hiện chuyển tiền, ví dụ: '19036789999'")
    private String sourceAccount;

    @JsonProperty(value = "destinationAccount", required = true)
    @JsonPropertyDescription("Số tài khoản thụ hưởng / nhận tiền, ví dụ: '0987654321'")
    private String destinationAccount;

    @JsonProperty(value = "recipientBank", required = true)
    @JsonPropertyDescription("Tên ngân hàng thụ hưởng nhận tiền, ví dụ: 'MBBank', 'Vietcombank', 'Techcombank'")
    private String recipientBank;

    @JsonProperty(value = "recipientName")
    @JsonPropertyDescription("Tên chủ tài khoản người nhận tiền, ví dụ: 'NGUYEN VAN A'")
    private String recipientName;

    @JsonProperty(value = "amount", required = true)
    @JsonPropertyDescription("Số tiền cần chuyển (VND), phải lớn hơn 0, ví dụ: 5000000")
    private BigDecimal amount;

    @JsonProperty(value = "note")
    @JsonPropertyDescription("Nội dung chuyển khoản hoặc ghi chú giao dịch, ví dụ: 'Chuyen tien tien nha thang 8'")
    private String note;
}
