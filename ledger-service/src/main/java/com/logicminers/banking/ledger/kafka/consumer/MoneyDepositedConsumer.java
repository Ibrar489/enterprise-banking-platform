package com.logicminers.banking.ledger.kafka.consumer;

import com.logicminers.banking.events.account.MoneyDepositedEvent;

import com.logicminers.banking.ledger.dto.request.PostTransactionRequest;
import com.logicminers.banking.ledger.kafka.mapper.EventToPostingRequestMapper;
import com.logicminers.banking.ledger.service.PostingEngine;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class MoneyDepositedConsumer {

    private final PostingEngine postingEngine;

    private final EventToPostingRequestMapper mapper;

    @KafkaListener(
            topics = "money-deposited",
            groupId = "ledger-service"
    )
    public void consume(
            MoneyDepositedEvent event
    ) {

        log.info("======================================");
        log.info("Money Deposited Event Received");
        log.info("Transaction Id : {}", event.getEventId());
        log.info("Account Number : {}", event.getAccountNumber());
        log.info("Amount         : {}", event.getAmount());
        log.info("Currency       : {}", event.getCurrency());
        log.info("======================================");

        PostTransactionRequest request =
                mapper.toPostTransactionRequest(event);

        postingEngine.postTransaction(request);

        log.info(
                "Ledger posting completed for {}",
                event.getEventId()
        );

    }

}