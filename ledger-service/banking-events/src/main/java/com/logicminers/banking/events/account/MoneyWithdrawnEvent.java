package com.logicminers.banking.events.account;

import com.logicminers.banking.events.common.BaseEvent;
import com.logicminers.banking.events.enums.Currency;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

import java.math.BigDecimal;

/**
 * ==========================================================
 * Money Withdrawn Integration Event
 * ==========================================================
 *
 * Published whenever money is withdrawn from an account.
 */
@Data
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class MoneyWithdrawnEvent extends BaseEvent {

    /**
     * Customer Identifier
     */
    private String customerId;

    /**
     * Account Number
     */
    private String accountNumber;

    /**
     * Withdrawn Amount
     */
    private BigDecimal amount;

    /**
     * Balance After Withdrawal
     */
    private BigDecimal currentBalance;

    /**
     * Currency
     */
    private Currency currency;

}