package com.logicminers.banking.notification.kafka.consumer;

import com.logicminers.banking.events.account.AccountUnfrozenEvent;
import com.logicminers.banking.notification.kafka.topic.KafkaTopics;
import com.logicminers.banking.notification.service.NotificationDispatcher;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class AccountUnfrozenConsumer {

    private final NotificationDispatcher notificationDispatcher;

    @KafkaListener(
            topics = KafkaTopics.ACCOUNT_UNFROZEN,
            groupId = "notification-service",
            containerFactory = "kafkaListenerContainerFactory"
    )
    public void consume(AccountUnfrozenEvent event) {

        log.info("======================================");
        log.info("Account Unfrozen Event Received");
        log.info("Account Number : {}", event.getAccountNumber());
        log.info("Customer Id    : {}", event.getCustomerId());
        log.info("======================================");

        notificationDispatcher.handleAccountUnfrozen(event);
    }
}