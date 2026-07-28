package com.logicminers.banking.ledger.service.impl;

import com.logicminers.banking.events.enums.JournalStatus;
import com.logicminers.banking.ledger.LedgerTransactionPostedEvent;
import com.logicminers.banking.ledger.LedgerTransactionReversedEvent;
import com.logicminers.banking.ledger.dto.request.PostTransactionRequest;
import com.logicminers.banking.ledger.dto.request.ReversalRequest;
import com.logicminers.banking.ledger.dto.response.PostTransactionResponse;
import com.logicminers.banking.ledger.dto.response.ReversalResponse;
import com.logicminers.banking.ledger.entity.Journal;
import com.logicminers.banking.ledger.entity.LedgerEntry;
import com.logicminers.banking.ledger.kafka.mapper.LedgerEventMapper;
import com.logicminers.banking.ledger.kafka.mapper.LedgerReversalEventMapper;
import com.logicminers.banking.ledger.kafka.producer.LedgerEventPublisher;
import com.logicminers.banking.ledger.kafka.producer.LedgerReversalEventPublisher;
import com.logicminers.banking.ledger.service.JournalService;
import com.logicminers.banking.ledger.service.LedgerEntryService;
import com.logicminers.banking.ledger.service.PostingEngine;
import com.logicminers.banking.ledger.service.posting.PostingStrategy;
import com.logicminers.banking.ledger.service.posting.PostingStrategyRegistry;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
@Slf4j
public class PostingEngineImpl implements PostingEngine {

    private final PostingStrategyRegistry strategyRegistry;
    private final JournalService journalService;
    private final LedgerEntryService ledgerEntryService;
    private final LedgerEventMapper ledgerEventMapper;
    private final LedgerEventPublisher ledgerEventPublisher;
    private final LedgerReversalEventMapper ledgerReversalEventMapper;

    private final LedgerReversalEventPublisher ledgerReversalEventPublisher;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public PostTransactionResponse postTransaction(
            PostTransactionRequest request
    ) {

        log.info(
                "Starting posting for transaction {}",
                request.getTransactionId()
        );

        // Idempotency Check
        if (journalService.existsByTransactionId(request.getTransactionId())) {

            throw new IllegalStateException(
                    "Transaction already posted: "
                            + request.getTransactionId()
            );
        }

        // Create Journal
        Journal journal =
                Journal.builder()
                        .transactionType(request.getTransactionType().name())
                        .status(JournalStatus.NEW)
                        .description(request.getDescription())
                        .build();

        journal =
                journalService.createJournal(journal);

        try {

            // Mark PROCESSING
            journal =
                    journalService.markProcessing(
                            journal.getId()
                    );

            PostingStrategy strategy =
                    strategyRegistry.getStrategy(
                            request.getTransactionType()
                    );

            PostTransactionResponse response =
                    strategy.post(
                            journal,
                            request
                    );

            // Mark SUCCESS
            journal = journalService.markSuccess(
                    journal.getId()
            );

            // Create Ledger Event
            LedgerTransactionPostedEvent event =
                    ledgerEventMapper.toEvent(
                            journal,
                            request,
                            JournalStatus.SUCCESS
                    );

            // Publish Event
            ledgerEventPublisher.publish(event);

            log.info(
                    "Posting completed successfully for {}",
                    journal.getTransactionId()
            );

            return response;

        } catch (Exception ex) {

            journalService.markFailed(
                    journal.getId()
            );

            log.error(
                    "Posting failed for {}",
                    journal.getTransactionId(),
                    ex
            );

            throw ex;
        }
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public ReversalResponse reverseTransaction(
            ReversalRequest request
    ) {

        log.info(
                "Starting reversal for transaction {}",
                request.getTransactionId()
        );

        // ==========================================================
        // Find Original Journal
        // ==========================================================

        Journal originalJournal =
                journalService.getByTransactionId(
                        request.getTransactionId()
                );

        if (journalService.existsReversal(
                originalJournal.getTransactionId()
        )) {

            throw new IllegalStateException(
                    "Transaction has already been reversed."
            );

        }

        // ==========================================================
        // Validate Journal Status
        // ==========================================================

        if (originalJournal.getStatus() != JournalStatus.SUCCESS) {

            throw new IllegalStateException(
                    "Only SUCCESS transactions can be reversed."
            );

        }

        // ==========================================================
        // Fetch Original Ledger Entries
        // ==========================================================

        var originalEntries =
                ledgerEntryService.getByJournalId(
                        originalJournal.getId()
                );

        log.info(
                "Found {} ledger entries for transaction {}",
                originalEntries.size(),
                originalJournal.getTransactionId()
        );

        // ==========================================================
        // Create Reversal Journal
        // ==========================================================

        Journal reversalJournal =
                Journal.builder()
                        .transactionType(
                                originalJournal.getTransactionType()
                        )
                        .description(
                                "REVERSAL : " + originalJournal.getDescription()
                        )
                        .status(
                                JournalStatus.NEW
                        )
                        .build();

        reversalJournal =
                journalService.createJournal(
                        reversalJournal
                );

        reversalJournal =
                journalService.markProcessing(
                        reversalJournal.getId()
                );

        log.info(
                "Created Reversal Journal {}",
                reversalJournal.getTransactionId()
        );

        // ==========================================================
        // Reverse Ledger Entries
        // ==========================================================

        for (LedgerEntry entry : originalEntries) {

            LedgerEntry reversalEntry =
                    LedgerEntry.builder()

                            .journal(reversalJournal)

                            .accountNumber(
                                    entry.getAccountNumber()
                            )

                            .entryType(
                                    entry.getEntryType().equals("DEBIT")
                                            ? "CREDIT"
                                            : "DEBIT"
                            )

                            .amount(
                                    entry.getAmount()
                            )

                            .balanceAfter(
                                    entry.getBalanceAfter()
                            )

                            .currency(
                                    entry.getCurrency()
                            )

                            .createdAt(
                                    LocalDateTime.now()
                            )

                            .build();

            ledgerEntryService.createLedgerEntry(
                    reversalEntry
            );

        }

        // ==========================================================
        // Mark Reversal Journal SUCCESS
        // ==========================================================

        reversalJournal =
                journalService.markSuccess(
                        reversalJournal.getId()
                );

        // ==========================================================
        // Mark Original Journal REVERSED
        // ==========================================================

        journalService.updateStatus(
                originalJournal.getId(),
                JournalStatus.REVERSED
        );

        // ==========================================================
        // Publish Reversal Event
        // ==========================================================

        LedgerTransactionReversedEvent event =
                ledgerReversalEventMapper.toEvent(
                        originalJournal,
                        reversalJournal,
                        request.getReason()
                );

        ledgerReversalEventPublisher.publish(event);

        log.info(
                "Transaction {} reversed successfully.",
                originalJournal.getTransactionId()
        );

        // ==========================================================
        // Response
        // ==========================================================

        return ReversalResponse.builder()
                .originalTransactionId(
                        originalJournal.getTransactionId()
                )
                .reversalTransactionId(
                        reversalJournal.getTransactionId()
                )
                .success(true)
                .message("Transaction reversed successfully.")
                .build();

    }
}