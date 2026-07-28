package com.logicminers.banking.ledger.service.impl;

import com.logicminers.banking.ledger.dto.response.HistoryResponse;
import com.logicminers.banking.ledger.repository.LedgerEntryRepository;
import com.logicminers.banking.ledger.service.LedgerHistoryService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class LedgerHistoryServiceImpl
        implements LedgerHistoryService {

    private final LedgerEntryRepository ledgerEntryRepository;

    @Override
    public List<HistoryResponse> getHistory(
            String accountNumber
    ) {

        log.info(
                "Fetching transaction history for {}",
                accountNumber
        );

        return ledgerEntryRepository
                .findByAccountNumberOrderByCreatedAtDesc(
                        accountNumber
                )
                .stream()
                .map(entry -> HistoryResponse.builder()

                        .transactionId(
                                entry.getJournal()
                                        .getTransactionId()
                        )

                        .accountNumber(
                                entry.getAccountNumber()
                        )

                        .transactionType(
                                entry.getJournal()
                                        .getTransactionType()
                        )

                        .entryType(
                                entry.getEntryType()
                        )

                        .amount(
                                entry.getAmount()
                        )

                        .currency(
                                entry.getCurrency()
                        )

                        .balanceAfter(
                                entry.getBalanceAfter()
                        )

                        .createdAt(
                                entry.getCreatedAt()
                        )

                        .build())

                .toList();

    }

    @Override
    public List<HistoryResponse> getStatement(
            String accountNumber,
            LocalDate from,
            LocalDate to
    ) {

        log.info(
                "Fetching statement for account {} from {} to {}",
                accountNumber,
                from,
                to
        );

        LocalDateTime fromDate =
                from.atStartOfDay();

        LocalDateTime toDate =
                to.atTime(
                        23,
                        59,
                        59
                );

        return ledgerEntryRepository
                .findByAccountNumberAndCreatedAtBetweenOrderByCreatedAtDesc(
                        accountNumber,
                        fromDate,
                        toDate
                )
                .stream()
                .map(entry -> HistoryResponse.builder()

                        .transactionId(
                                entry.getJournal()
                                        .getTransactionId()
                        )

                        .accountNumber(
                                entry.getAccountNumber()
                        )

                        .transactionType(
                                entry.getJournal()
                                        .getTransactionType()
                        )

                        .entryType(
                                entry.getEntryType()
                        )

                        .amount(
                                entry.getAmount()
                        )

                        .currency(
                                entry.getCurrency()
                        )

                        .balanceAfter(
                                entry.getBalanceAfter()
                        )

                        .createdAt(
                                entry.getCreatedAt()
                        )

                        .build())

                .toList();

    }

}