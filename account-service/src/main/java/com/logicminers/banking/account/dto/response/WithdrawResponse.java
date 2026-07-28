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
public class WithdrawResponse {

    /**
     * Bank account number.
     */
    private String accountNumber;

    /**
     * Balance before withdrawal.
     */
    private BigDecimal previousBalance;

    /**
     * Withdrawn amount.
     */
    private BigDecimal withdrawnAmount;

    /**
     * Balance after withdrawal.
     */
    private BigDecimal currentBalance;

    /**
     * Success message.
     */
    private String message;

}