package com.logicminers.banking.notification.kafka.consumer;

import com.logicminers.banking.events.account.MoneyTransferredEvent;
import com.logicminers.banking.notification.kafka.topic.KafkaTopics;
import com.logicminers.banking.notification.service.NotificationDispatcher;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class MoneyTransferredConsumer {

    private final NotificationDispatcher notificationDispatcher;

    @KafkaListener(
            topics = KafkaTopics.MONEY_TRANSFERRED,
            groupId = "notification-service",
            containerFactory = "kafkaListenerContainerFactory"
    )
    public void consume(MoneyTransferredEvent event) {

        log.info("======================================");
        log.info("Money Transferred Event Received");
        log.info("Source Account : {}", event.getSourceAccountNumber());
        log.info("Target Account : {}", event.getTargetAccountNumber());
//        log.info("Customer Id    : {}", event.getCustomerId());
        log.info("Amount         : {}", event.getAmount());
        log.info("Currency       : {}", event.getCurrency());
        log.info("======================================");

        notificationDispatcher.handleMoneyTransferred(event);
    }
}