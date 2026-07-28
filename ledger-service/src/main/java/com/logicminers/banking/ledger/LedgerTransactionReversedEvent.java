package com.logicminers.banking.ledger;

import com.logicminers.banking.events.enums.JournalStatus;
import lombok.*;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class LedgerTransactionReversedEvent {

    /**
     * Original Transaction
     */
    private String originalTransactionId;

    /**
     * Reversal Transaction
     */
    private String reversalTransactionId;

    /**
     * Status
     */
    private JournalStatus status;

    /**
     * Reason
     */
    private String reason;

    /**
     * Time
     */
    private LocalDateTime reversedAt;

}