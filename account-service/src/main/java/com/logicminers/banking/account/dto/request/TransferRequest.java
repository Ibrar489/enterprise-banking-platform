package com.logicminers.banking.account.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
public class TransferRequest {

    /**
     * Sender Account Number
     */
    @NotBlank(message = "Source account number is required")
    private String sourceAccountNumber;

    /**
     * Receiver Account Number
     */
    @NotBlank(message = "Target account number is required")
    private String targetAccountNumber;

    /**
     * Amount to transfer
     */
    @NotNull(message = "Transfer amount is required")
    @Positive(message = "Transfer amount must be greater than zero")
    private BigDecimal amount;
}