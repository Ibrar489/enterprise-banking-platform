package com.logicminers.banking.notification.kafka.consumer;

import com.logicminers.banking.events.account.AccountFrozenEvent;
import com.logicminers.banking.notification.kafka.topic.KafkaTopics;
import com.logicminers.banking.notification.service.NotificationDispatcher;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class AccountFrozenConsumer {

    private final NotificationDispatcher notificationDispatcher;

    @KafkaListener(
            topics = KafkaTopics.ACCOUNT_FROZEN,
            groupId = "notification-service",
            containerFactory = "kafkaListenerContainerFactory"
    )
    public void consume(AccountFrozenEvent event) {

        log.info("======================================");
        log.info("Account Frozen Event Received");
        log.info("Account Number : {}", event.getAccountNumber());
        log.info("Customer Id    : {}", event.getCustomerId());
        log.info("======================================");

        notificationDispatcher.handleAccountFrozen(event);
    }
}