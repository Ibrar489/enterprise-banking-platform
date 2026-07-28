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
 * Money Transferred Integration Event
 * ==========================================================
 *
 * Published whenever money is transferred
 * from one account to another.
 */
@Data
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class MoneyTransferredEvent extends BaseEvent {

    /**
     * Source Account Number
     */
    private String sourceAccountNumber;

    /**
     * Target Account Number
     */
    private String targetAccountNumber;

    /**
     * Source Customer ID
     */
    private String sourceCustomerId;

    /**
     * Target Customer ID
     */
    private String targetCustomerId;

    /**
     * Transfer Amount
     */
    private BigDecimal amount;

    /**
     * Currency
     */
    private Currency currency;

    /**
     * Source Balance After Transfer
     */
    private BigDecimal sourceBalanceAfter;

    /**
     * Target Balance After Transfer
     */
    private BigDecimal targetBalanceAfter;

}