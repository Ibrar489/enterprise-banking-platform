package com.logicminers.banking.ledger;

import com.logicminers.banking.events.enums.Currency;
import com.logicminers.banking.events.enums.JournalStatus;
import com.logicminers.banking.events.enums.TransactionType;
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
public class LedgerTransactionPostedEvent {

    /**
     * ==========================================
     * Transaction Information
     * ==========================================
     */
    private String transactionId;

    private Long journalId;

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
     * Posting Information
     * ==========================================
     */
    private JournalStatus status;

    private String description;

    private LocalDateTime postedAt;

}