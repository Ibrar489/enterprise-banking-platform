package com.logicminers.banking.notification.kafka.consumer;

import com.logicminers.banking.events.account.MoneyWithdrawnEvent;
import com.logicminers.banking.notification.kafka.topic.KafkaTopics;
import com.logicminers.banking.notification.service.NotificationDispatcher;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class MoneyWithdrawnConsumer {

    private final NotificationDispatcher notificationDispatcher;

    @KafkaListener(
            topics = KafkaTopics.MONEY_WITHDRAWN,
            groupId = "notification-service",
            containerFactory = "kafkaListenerContainerFactory"
    )
    public void consume(MoneyWithdrawnEvent event) {

        log.info("======================================");
        log.info("Money Withdrawn Event Received");
        log.info("Account Number : {}", event.getAccountNumber());
        log.info("Customer Id    : {}", event.getCustomerId());
        log.info("Amount         : {}", event.getAmount());
        log.info("Currency       : {}", event.getCurrency());
        log.info("Balance        : {}", event.getCurrentBalance());
        log.info("======================================");

        notificationDispatcher.handleMoneyWithdrawn(event);
    }
}