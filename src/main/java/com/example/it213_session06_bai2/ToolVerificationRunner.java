package com.example.it213_session06_bai2;

import com.example.it213_session06_bai2.dto.TransferRequest;
import com.example.it213_session06_bai2.dto.TransferResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.math.BigDecimal;
import java.util.function.Function;

@Slf4j
@Configuration
public class ToolVerificationRunner {

    @Bean
    public CommandLineRunner verifyToolRegistration(
            ApplicationContext context,
            Function<TransferRequest, TransferResponse> bankTransferTool) {
        return args -> {
            log.info("================================================================================");
            log.info("             SPRING AI TOOL (FUNCTION BEAN) REGISTRATION VERIFICATION            ");
            log.info("================================================================================");

            boolean beanExists = context.containsBean("bankTransferTool");
            log.info(">> Check Bean 'bankTransferTool' exists in ApplicationContext: {}", beanExists);

            if (beanExists) {
                Object bean = context.getBean("bankTransferTool");
                log.info(">> Bean Class: {}", bean.getClass().getName());
                log.info(">> Bean is instance of java.util.function.Function: {}", bean instanceof Function);
            }

            log.info("--------------------------------------------------------------------------------");
            log.info(">> Thử nghiệm Test Case 1: Chuyển khoản thành công (đủ số dư)");
            TransferRequest successReq = TransferRequest.builder()
                    .sourceAccountNumber("19034567890")
                    .destinationAccountNumber("98765432109")
                    .amount(new BigDecimal("2500000"))
                    .description("Thanh toan tien thue nha thang 8")
                    .build();
            TransferResponse successRes = bankTransferTool.apply(successReq);
            log.info(">> Kết quả Test Case 1: Status={}, TransactionId={}, Msg={}", 
                    successRes.getStatus(), successRes.getTransactionId(), successRes.getMessage());

            log.info("--------------------------------------------------------------------------------");
            log.info(">> Thử nghiệm Test Case 2: Chuyển khoản thất bại (vượt quá số dư 10tr)");
            TransferRequest failReq = TransferRequest.builder()
                    .sourceAccountNumber("19034567890")
                    .destinationAccountNumber("98765432109")
                    .amount(new BigDecimal("50000000"))
                    .description("Mua oto")
                    .build();
            TransferResponse failRes = bankTransferTool.apply(failReq);
            log.info(">> Kết quả Test Case 2: Status={}, Msg={}", 
                    failRes.getStatus(), failRes.getMessage());

            log.info("================================================================================");
            log.info("       XÁC NHẬN: TOOL 'bankTransferTool' ĐÃ SẴN SÀNG ĐƯỢC SPRING AI SỬ DỤNG      ");
            log.info("================================================================================");
        };
    }
}
