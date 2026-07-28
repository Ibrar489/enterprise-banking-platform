package com.logicminers.banking.account.kafka.consumer;

import com.logicminers.banking.ledger.LedgerTransactionPostedEvent;
import com.logicminers.banking.account.service.ledger.LedgerPostingHandler;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class LedgerTransactionPostedConsumer {

    private final LedgerPostingHandler ledgerPostingHandler;

    @KafkaListener(
            topics = "ledger_events"
    )
    public void consume(
            LedgerTransactionPostedEvent event
    ) {

        log.info("====================================");
        log.info("Ledger Transaction Posted Received");
        log.info("Transaction : {}", event.getTransactionId());
        log.info("Journal Id  : {}", event.getJournalId());
        log.info("Type        : {}", event.getTransactionType());
        log.info("Amount      : {}", event.getAmount());
        log.info("====================================");

        ledgerPostingHandler.handle(event);

    }

}