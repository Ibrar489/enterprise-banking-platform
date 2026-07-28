package com.logicminers.banking.ledger.kafka.producer;

import com.logicminers.banking.ledger.LedgerTransactionReversedEvent;
import com.logicminers.banking.ledger.kafka.topic.KafkaTopics;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class LedgerReversalEventPublisher {

    private final KafkaTemplate<String, Object> kafkaTemplate;

    public void publish(
            LedgerTransactionReversedEvent event
    ) {

        log.info(
                "Publishing LedgerTransactionReversedEvent for transaction {}",
                event.getReversalTransactionId()
        );

        kafkaTemplate.send(
                KafkaTopics.LEDGER_EVENTS,
                event.getReversalTransactionId(),
                event
        );

        log.info(
                "LedgerTransactionReversedEvent published successfully."
        );

    }

}