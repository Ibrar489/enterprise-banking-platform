package com.logicminers.banking.account.client.dto;

import com.logicminers.banking.events.enums.Currency;
import com.logicminers.banking.events.enums.TransactionType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class LedgerPostTransactionRequest {

    /**
     * ==========================================
     * Transaction Information
     * ==========================================
     */
    private String transactionId;

    private TransactionType transactionType;

    /**
     * ==========================================
     * Account Information
     * ==========================================
     */
    private String sourceAccountNumber;

    private String destinationAccountNumber;

    /**
     * ==========================================
     * Monetary Information
     * ==========================================
     */
    private BigDecimal amount;

    private Currency currency;

    /**
     * ==========================================
     * Description
     * ==========================================
     */
    private String description;

}