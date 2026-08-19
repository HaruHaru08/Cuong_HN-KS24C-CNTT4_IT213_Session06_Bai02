package com.example.it213_session06_bai2.config;

import com.example.it213_session06_bai2.dto.TransferRequest;
import com.example.it213_session06_bai2.dto.TransferResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Description;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;
import java.util.function.Function;

@Slf4j
@Configuration
public class BankTransferToolConfig {

    // Giả lập số dư tài khoản nguồn trong hệ thống Core Banking (ví dụ: 10,000,000 VND)
    private static final BigDecimal MOCK_INITIAL_BALANCE = new BigDecimal("10000000");

    @Bean
    @Description("Công cụ thực hiện chuyển khoản ngân hàng (Bank Transfer Tool). " +
                 "Sử dụng công cụ này khi người dùng yêu cầu chuyển tiền giữa các tài khoản ngân hàng. " +
                 "Đầu vào bao gồm: sourceAccountNumber (tài khoản nguồn), destinationAccountNumber (tài khoản đích), " +
                 "amount (số tiền) và description (nội dung chuyển khoản).")
    public Function<TransferRequest, TransferResponse> bankTransferTool() {
        return request -> {
            log.info(">>> [Core Banking] Nhận yêu cầu chuyển khoản từ tool:");
            log.info("    - Nguồn: {}", request.getSourceAccountNumber());
            log.info("    - Đích: {}", request.getDestinationAccountNumber());
            log.info("    - Số tiền: {} VND", request.getAmount());
            log.info("    - Nội dung: {}", request.getDescription());

            // 1. Kiểm tra tính hợp lệ của số tiền
            if (request.getAmount() == null || request.getAmount().compareTo(BigDecimal.ZERO) <= 0) {
                log.warn("<<< [Core Banking] Giao dịch thất bại: Số tiền chuyển phải lớn hơn 0");
                return TransferResponse.builder()
                        .status(TransferResponse.Status.FAILED)
                        .message("Giao dịch thất bại: Số tiền chuyển phải lớn hơn 0")
                        .sourceAccountNumber(request.getSourceAccountNumber())
                        .destinationAccountNumber(request.getDestinationAccountNumber())
                        .amount(request.getAmount())
                        .timestamp(LocalDateTime.now())
                        .build();
            }

            // 2. Giả lập kiểm tra số dư tài khoản nguồn
            if (request.getAmount().compareTo(MOCK_INITIAL_BALANCE) > 0) {
                log.warn("<<< [Core Banking] Giao dịch thất bại: Số dư tài khoản không đủ. Số dư hiện tại: {} VND, Số tiền cần chuyển: {} VND",
                        MOCK_INITIAL_BALANCE, request.getAmount());
                return TransferResponse.builder()
                        .status(TransferResponse.Status.FAILED)
                        .message(String.format("Giao dịch thất bại: Số dư khả dụng không đủ (Số dư hiện tại: %s VND)", MOCK_INITIAL_BALANCE))
                        .sourceAccountNumber(request.getSourceAccountNumber())
                        .destinationAccountNumber(request.getDestinationAccountNumber())
                        .amount(request.getAmount())
                        .timestamp(LocalDateTime.now())
                        .build();
            }

            // 3. Thực hiện trừ tiền & trả về giao dịch thành công
            String transactionId = "TXN-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
            log.info("<<< [Core Banking] Chuyển khoản thành công! Transaction ID: {}", transactionId);

            return TransferResponse.builder()
                    .status(TransferResponse.Status.SUCCESS)
                    .transactionId(transactionId)
                    .message("Chuyển khoản thành công")
                    .sourceAccountNumber(request.getSourceAccountNumber())
                    .destinationAccountNumber(request.getDestinationAccountNumber())
                    .amount(request.getAmount())
                    .timestamp(LocalDateTime.now())
                    .build();
        };
    }
}
