package com.logicminers.banking.notification.kafka.consumer;

import com.logicminers.banking.events.account.MoneyDepositedEvent;
import com.logicminers.banking.notification.kafka.topic.KafkaTopics;
import com.logicminers.banking.notification.service.NotificationDispatcher;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class MoneyDepositedConsumer {

    private final NotificationDispatcher notificationDispatcher;

    @KafkaListener(
            topics = KafkaTopics.MONEY_DEPOSITED,
            groupId = "notification-service",
            containerFactory = "kafkaListenerContainerFactory"
    )
    public void consume(MoneyDepositedEvent event) {

        log.info("======================================");
        log.info("Money Deposited Event Received");
        log.info("Account Number : {}", event.getAccountNumber());
        log.info("Customer Id    : {}", event.getCustomerId());
        log.info("Amount         : {}", event.getAmount());
        log.info("Currency       : {}", event.getCurrency());
        log.info("Balance        : {}", event.getCurrentBalance());
        log.info("======================================");

        notificationDispatcher.handleMoneyDeposited(event);
    }
}