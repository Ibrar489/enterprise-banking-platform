package com.logicminers.banking.account.kafka.producer;

import com.logicminers.banking.account.kafka.topic.KafkaTopics;
import com.logicminers.banking.events.account.AccountBlockedEvent;
import com.logicminers.banking.events.account.AccountClosedEvent;
import com.logicminers.banking.events.account.AccountCreatedEvent;
import com.logicminers.banking.events.account.AccountFrozenEvent;
import com.logicminers.banking.events.account.AccountUnfrozenEvent;
import com.logicminers.banking.events.account.MoneyDepositedEvent;
import com.logicminers.banking.events.account.MoneyTransferredEvent;
import com.logicminers.banking.events.account.MoneyWithdrawnEvent;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class AccountEventProducer {

    private final KafkaTemplate<String, Object> kafkaTemplate;

    /**
     * Publish Money Deposited Event
     */
    public void publishMoneyDeposited(
            MoneyDepositedEvent event
    ) {

        log.info(
                "Publishing MoneyDepositedEvent for account {}",
                event.getAccountNumber()
        );

        kafkaTemplate.send(
                KafkaTopics.MONEY_DEPOSITED,
                event.getAccountNumber(),
                event
        );

        log.info(
                "MoneyDepositedEvent published successfully."
        );
    }

    /**
     * Publish Money Withdrawn Event
     */
    public void publishMoneyWithdrawn(
            MoneyWithdrawnEvent event
    ) {

        log.info(
                "Publishing MoneyWithdrawnEvent for account {}",
                event.getAccountNumber()
        );

        kafkaTemplate.send(
                KafkaTopics.MONEY_WITHDRAWN,
                event.getAccountNumber(),
                event
        );

        log.info(
                "MoneyWithdrawnEvent published successfully."
        );
    }

    /**
     * Publish Money Transferred Event
     */
    public void publishMoneyTransferred(
            MoneyTransferredEvent event
    ) {

        log.info(
                "Publishing MoneyTransferredEvent from {} to {}",
                event.getSourceAccountNumber(),
                event.getTargetAccountNumber()
        );

        kafkaTemplate.send(
                KafkaTopics.MONEY_TRANSFERRED,
                event.getSourceAccountNumber(),
                event
        );

        log.info(
                "MoneyTransferredEvent published successfully."
        );
    }

    /**
     * Publish Account Created Event
     */
    public void publishAccountCreated(
            AccountCreatedEvent event
    ) {

        log.info(
                "Publishing AccountCreatedEvent for account {}",
                event.getAccountNumber()
        );

        kafkaTemplate.send(
                KafkaTopics.ACCOUNT_CREATED,
                event.getAccountNumber(),
                event
        );

        log.info(
                "AccountCreatedEvent published successfully."
        );
    }

    /**
     * Publish Account Frozen Event
     */
    public void publishAccountFrozen(
            AccountFrozenEvent event
    ) {

        log.info(
                "Publishing AccountFrozenEvent for account {}",
                event.getAccountNumber()
        );

        kafkaTemplate.send(
                KafkaTopics.ACCOUNT_FROZEN,
                event.getAccountNumber(),
                event
        );

        log.info(
                "AccountFrozenEvent published successfully."
        );
    }

    /**
     * Publish Account Unfrozen Event
     */
    public void publishAccountUnfrozen(
            AccountUnfrozenEvent event
    ) {

        log.info(
                "Publishing AccountUnfrozenEvent for account {}",
                event.getAccountNumber()
        );

        kafkaTemplate.send(
                KafkaTopics.ACCOUNT_UNFROZEN,
                event.getAccountNumber(),
                event
        );

        log.info(
                "AccountUnfrozenEvent published successfully."
        );
    }

    /**
     * Publish Account Blocked Event
     */
    public void publishAccountBlocked(
            AccountBlockedEvent event
    ) {

        log.info(
                "Publishing AccountBlockedEvent for account {}",
                event.getAccountNumber()
        );

        kafkaTemplate.send(
                KafkaTopics.ACCOUNT_BLOCKED,
                event.getAccountNumber(),
                event
        );

        log.info(
                "AccountBlockedEvent published successfully."
        );
    }

    /**
     * Publish Account Closed Event
     */
    public void publishAccountClosed(
            AccountClosedEvent event
    ) {

        log.info(
                "Publishing AccountClosedEvent for account {}",
                event.getAccountNumber()
        );

        kafkaTemplate.send(
                KafkaTopics.ACCOUNT_CLOSED,
                event.getAccountNumber(),
                event
        );

        log.info(
                "AccountClosedEvent published successfully."
        );
    }
}