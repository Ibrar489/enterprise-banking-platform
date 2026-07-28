package com.logicminers.banking.account.kafka.mapper;

import com.logicminers.banking.account.entity.Account;
import com.logicminers.banking.events.account.AccountCreatedEvent;
import com.logicminers.banking.events.enums.AccountStatus;
import com.logicminers.banking.events.enums.AccountType;
import com.logicminers.banking.events.enums.Currency;
import com.logicminers.banking.events.enums.EventType;

import java.time.LocalDateTime;
import java.util.UUID;

public final class AccountEventMapper {

    private AccountEventMapper() {
    }

    public static AccountCreatedEvent toAccountCreatedEvent(Account account) {

        return AccountCreatedEvent.builder()
                .eventId(UUID.randomUUID())
                .eventType(EventType.ACCOUNT_CREATED)
                .occurredAt(LocalDateTime.now())

                .customerId(account.getCustomerId().toString())
                .customerName(null) // We don't have this in Account entity
                .accountNumber(account.getAccountNumber())
                .iban(account.getIban())

                .accountType(
                        AccountType.valueOf(account.getAccountType().name())
                )

                .currency(
                        Currency.valueOf(account.getCurrency().name())
                )

                .status(
                        AccountStatus.valueOf(account.getStatus().name())
                )

                .build();
    }
}