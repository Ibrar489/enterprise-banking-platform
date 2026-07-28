package com.logicminers.banking.ledger.kafka.mapper;

import com.logicminers.banking.events.account.MoneyDepositedEvent;
import com.logicminers.banking.events.account.MoneyTransferredEvent;
import com.logicminers.banking.events.account.MoneyWithdrawnEvent;
import com.logicminers.banking.ledger.dto.request.PostTransactionRequest;
import com.logicminers.banking.ledger.enums.Currency;
import com.logicminers.banking.ledger.enums.TransactionType;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class EventToPostingRequestMapper {

    /**
     * ==========================================================
     * Money Deposited Event -> PostTransactionRequest
     * ==========================================================
     */
    public PostTransactionRequest toPostTransactionRequest(
            MoneyDepositedEvent event
    ) {

        log.info(
                "Mapping MoneyDepositedEvent {}",
                event.getEventId()
        );

        return PostTransactionRequest.builder()
                .transactionId(
                        event.getEventId().toString()
                )
                .transactionType(
                        TransactionType.DEPOSIT
                )
                .sourceAccountNumber(
                        "CASH_GL_ACCOUNT"
                )
                .destinationAccountNumber(
                        event.getAccountNumber()
                )
                .amount(
                        event.getAmount()
                )
                .currency(
                        Currency.valueOf(
                                event.getCurrency().name()
                        )
                )
                .description(
                        "Cash Deposit"
                )
                .build();
    }

    /**
     * ==========================================================
     * Money Withdrawn Event -> PostTransactionRequest
     * ==========================================================
     */
    public PostTransactionRequest toPostTransactionRequest(
            MoneyWithdrawnEvent event
    ) {

        log.info(
                "Mapping MoneyWithdrawnEvent {}",
                event.getEventId()
        );

        return PostTransactionRequest.builder()
                .transactionId(
                        event.getEventId().toString()
                )
                .transactionType(
                        TransactionType.WITHDRAW
                )
                .sourceAccountNumber(
                        event.getAccountNumber()
                )
                .destinationAccountNumber(
                        "CASH_GL_ACCOUNT"
                )
                .amount(
                        event.getAmount()
                )
                .currency(
                        Currency.valueOf(
                                event.getCurrency().name()
                        )
                )
                .description(
                        "Cash Withdrawal"
                )
                .build();
    }

    /**
     * ==========================================================
     * Money Transferred Event -> PostTransactionRequest
     * ==========================================================
     */
    public PostTransactionRequest toPostTransactionRequest(
            MoneyTransferredEvent event
    ) {

        log.info(
                "Mapping MoneyTransferredEvent {}",
                event.getEventId()
        );

        return PostTransactionRequest.builder()
                .transactionId(
                        event.getEventId().toString()
                )
                .transactionType(
                        TransactionType.TRANSFER
                )
                .sourceAccountNumber(
                        event.getSourceAccountNumber()
                )
                .destinationAccountNumber(
                        event.getTargetAccountNumber()
                )
                .amount(
                        event.getAmount()
                )
                .currency(
                        Currency.valueOf(
                                event.getCurrency().name()
                        )
                )
                .description(
                        "Account Transfer"
                )
                .build();
    }

}