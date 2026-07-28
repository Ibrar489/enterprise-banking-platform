package com.logicminers.banking.ledger.kafka.consumer;

import com.logicminers.banking.events.account.MoneyWithdrawnEvent;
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
public class MoneyWithdrawnConsumer {

    private final PostingEngine postingEngine;

    private final EventToPostingRequestMapper mapper;

    @KafkaListener(
            topics = "money-withdrawn",
            groupId = "ledger-service"
    )
    public void consume(
            MoneyWithdrawnEvent event
    ) {

        log.info("======================================");
        log.info("Money Withdrawn Event Received");
        log.info("Transaction Id : {}", event.getEventId());
        log.info("Account Number : {}", event.getAccountNumber());
        log.info("Amount         : {}", event.getAmount());
        log.info("Currency       : {}", event.getCurrency());
        log.info("======================================");

        PostTransactionRequest request =
                mapper.toPostTransactionRequest(event);

        postingEngine.postTransaction(request);

        log.info(
                "Withdrawal posted successfully for {}",
                event.getEventId()
        );

    }

}