package com.logicminers.banking.account.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TransferResponse {

    /**
     * Sender Account
     */
    private String sourceAccountNumber;

    /**
     * Receiver Account
     */
    private String targetAccountNumber;

    /**
     * Amount transferred
     */
    private BigDecimal transferredAmount;

    /**
     * Sender Balance After Transfer
     */
    private BigDecimal sourceCurrentBalance;

    /**
     * Receiver Balance After Transfer
     */
    private BigDecimal targetCurrentBalance;

    /**
     * Response Message
     */
    private String message;
}