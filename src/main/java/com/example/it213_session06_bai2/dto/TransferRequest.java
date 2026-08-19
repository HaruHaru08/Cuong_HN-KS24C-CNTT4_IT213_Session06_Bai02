package com.example.it213_session06_bai2.dto;

import com.fasterxml.jackson.annotation.JsonClassDescription;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyDescription;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonClassDescription("Yêu cầu thực hiện giao dịch chuyển khoản ngân hàng giữa 2 tài khoản")
public class TransferRequest {

    @JsonProperty(required = true)
    @JsonPropertyDescription("Số tài khoản nguồn trích tiền (người gửi)")
    private String sourceAccountNumber;

    @JsonProperty(required = true)
    @JsonPropertyDescription("Số tài khoản đích nhận tiền (người nhận)")
    private String destinationAccountNumber;

    @JsonProperty(required = true)
    @JsonPropertyDescription("Số tiền cần chuyển (phải là số dương, ví dụ: 500000)")
    private BigDecimal amount;

    @JsonPropertyDescription("Nội dung chuyển khoản hoặc ghi chú giao dịch")
    private String description;
}
