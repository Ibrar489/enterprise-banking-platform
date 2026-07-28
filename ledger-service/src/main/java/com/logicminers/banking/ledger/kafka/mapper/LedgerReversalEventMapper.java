package com.logicminers.banking.ledger.kafka.mapper;

import com.logicminers.banking.events.enums.JournalStatus;
import com.logicminers.banking.ledger.LedgerTransactionReversedEvent;
import com.logicminers.banking.ledger.entity.Journal;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class LedgerReversalEventMapper {

    public LedgerTransactionReversedEvent toEvent(
            Journal originalJournal,
            Journal reversalJournal,
            String reason
    ) {

        return LedgerTransactionReversedEvent.builder()

                .originalTransactionId(
                        originalJournal.getTransactionId()
                )

                .reversalTransactionId(
                        reversalJournal.getTransactionId()
                )

                .status(
                        JournalStatus.SUCCESS
                )

                .reason(
                        reason
                )

                .reversedAt(
                        LocalDateTime.now()
                )

                .build();

    }

}