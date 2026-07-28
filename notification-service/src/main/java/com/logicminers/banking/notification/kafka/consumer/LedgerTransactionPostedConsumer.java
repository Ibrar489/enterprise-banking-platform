package com.logicminers.banking.notification.kafka.consumer;

import com.logicminers.banking.ledger.LedgerTransactionPostedEvent;
import com.logicminers.banking.notification.kafka.topic.KafkaTopics;
import com.logicminers.banking.notification.service.NotificationDispatcher;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class LedgerTransactionPostedConsumer {

    private final NotificationDispatcher notificationDispatcher;

    @KafkaListener(
            topics = KafkaTopics.LEDGER_EVENTS,
            groupId = "notification-service",
            containerFactory = "kafkaListenerContainerFactory"
    )
    public void consume(
            LedgerTransactionPostedEvent event
    ) {

        log.info("======================================");
        log.info("Ledger Transaction Posted Event Received");
        log.info("Transaction Id : {}", event.getTransactionId());
        log.info("Journal Id     : {}", event.getJournalId());
        log.info("Transaction    : {}", event.getTransactionType());
        log.info("Amount         : {}", event.getAmount());
        log.info("Currency       : {}", event.getCurrency());
        log.info("Status         : {}", event.getStatus());
        log.info("======================================");

        notificationDispatcher.handleLedgerTransactionPosted(
                event
        );

    }
}