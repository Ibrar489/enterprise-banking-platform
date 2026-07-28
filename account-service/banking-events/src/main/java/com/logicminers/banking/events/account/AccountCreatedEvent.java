package com.logicminers.banking.events.account;

import com.logicminers.banking.events.common.BaseEvent;
import com.logicminers.banking.events.enums.AccountStatus;
import com.logicminers.banking.events.enums.AccountType;
import com.logicminers.banking.events.enums.Currency;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

/**
 * ==========================================================
 * Account Created Integration Event
 * ==========================================================
 *
 * Published whenever a new bank account
 * is successfully created.
 */
@Data
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class AccountCreatedEvent extends BaseEvent {

    /**
     * Customer Identifier
     */
    private String customerId;

    /**
     * Account Number
     */
    private String accountNumber;

    private String customerName;

    /**
     * IBAN
     */
    private String iban;

    /**
     * Account Type
     */
    private AccountType accountType;

    /**
     * Currency
     */
    private Currency currency;

    /**
     * Current Status
     */
    private AccountStatus status;

}