package com.logicminers.banking.ledger.kafka.producer;

import com.logicminers.banking.ledger.LedgerTransactionPostedEvent;
import com.logicminers.banking.ledger.kafka.topic.KafkaTopics;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class LedgerEventPublisher {

    private final KafkaTemplate<String, Object> kafkaTemplate;

    /**
     * ==========================================================
     * Publish Ledger Transaction Posted Event
     * ==========================================================
     */
    public void publish(
            LedgerTransactionPostedEvent event
    ) {

        log.info(
                "Publishing LedgerTransactionPostedEvent for transaction {}",
                event.getTransactionId()
        );

        kafkaTemplate.send(
                KafkaTopics.LEDGER_EVENTS,
                event.getTransactionId(),
                event
        );

        log.info(
                "LedgerTransactionPostedEvent published successfully."
        );

    }

}