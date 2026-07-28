package com.logicminers.banking.ledger.kafka.mapper;

import com.logicminers.banking.events.enums.Currency;
import com.logicminers.banking.events.enums.JournalStatus;
import com.logicminers.banking.events.enums.TransactionType;
import com.logicminers.banking.ledger.LedgerTransactionPostedEvent;
import com.logicminers.banking.ledger.dto.request.PostTransactionRequest;
import com.logicminers.banking.ledger.entity.Journal;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class LedgerEventMapper {

    public LedgerTransactionPostedEvent toEvent(
            Journal journal,
            PostTransactionRequest request,
            JournalStatus status
    ) {

        return LedgerTransactionPostedEvent.builder()

                // ==========================================
                // Transaction Information
                // ==========================================

                .transactionId(
                        journal.getTransactionId()
                )

                .journalId(
                        journal.getId()
                )

                .transactionType(
                        TransactionType.valueOf(
                                request.getTransactionType().name()
                        )
                )

                // ==========================================
                // Account Information
                // ==========================================

                .sourceAccountNumber(
                        request.getSourceAccountNumber()
                )

                .destinationAccountNumber(
                        request.getDestinationAccountNumber()
                )

                // ==========================================
                // Monetary Information
                // ==========================================

                .amount(
                        request.getAmount()
                )

                .currency(
                        Currency.valueOf(
                                request.getCurrency().name()
                        )
                )

                // ==========================================
                // Posting Information
                // ==========================================

                .status(
                        status
                )

                .description(
                        journal.getDescription()
                )

                .postedAt(
                        LocalDateTime.now()
                )

                .build();

    }

}