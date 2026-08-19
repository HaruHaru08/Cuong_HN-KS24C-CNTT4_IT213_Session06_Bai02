package com.example.it213_session06_bai2.dto;

import com.fasterxml.jackson.annotation.JsonClassDescription;
import com.fasterxml.jackson.annotation.JsonPropertyDescription;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonClassDescription("Kết quả phản hồi sau khi xử lý giao dịch chuyển khoản từ hệ thống Core Banking")
public class TransferResponse {

    @JsonPropertyDescription("Trạng thái giao dịch (SUCCESS hoặc FAILED)")
    private Status status;

    @JsonPropertyDescription("Mã định danh giao dịch duy nhất do Core Banking sinh ra")
    private String transactionId;

    @JsonPropertyDescription("Thông điệp chi tiết phản hồi kết quả giao dịch")
    private String message;

    @JsonPropertyDescription("Số tài khoản nguồn trích tiền")
    private String sourceAccountNumber;

    @JsonPropertyDescription("Số tài khoản đích nhận tiền")
    private String destinationAccountNumber;

    @JsonPropertyDescription("Số tiền đã thực hiện chuyển")
    private BigDecimal amount;

    @JsonPropertyDescription("Thời gian hoàn tất xử lý giao dịch")
    private LocalDateTime timestamp;

    public enum Status {
        SUCCESS,
        FAILED
    }
}
