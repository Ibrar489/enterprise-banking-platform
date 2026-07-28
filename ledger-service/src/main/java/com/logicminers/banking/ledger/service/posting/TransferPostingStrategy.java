package com.logicminers.banking.ledger.service.posting;

import com.logicminers.banking.ledger.dto.request.PostTransactionRequest;
import com.logicminers.banking.ledger.dto.response.PostTransactionResponse;
import com.logicminers.banking.ledger.entity.Journal;
import com.logicminers.banking.ledger.entity.LedgerEntry;
import com.logicminers.banking.events.enums.JournalStatus;
import com.logicminers.banking.ledger.enums.TransactionType;
import com.logicminers.banking.ledger.exception.InvalidPostingRequestException;
import com.logicminers.banking.ledger.exception.PostingFailedException;
import com.logicminers.banking.ledger.service.JournalService;
import com.logicminers.banking.ledger.service.LedgerEntryService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Component
@RequiredArgsConstructor
@Slf4j
public class TransferPostingStrategy implements PostingStrategy {

    private final JournalService journalService;
    private final LedgerEntryService ledgerEntryService;

    @Override
    public TransactionType getTransactionType() {
        return TransactionType.TRANSFER;
    }

    @Override
    public PostTransactionResponse post(Journal journal , PostTransactionRequest request) {
        validateRequest(request);

        if (journalService.existsByTransactionId(request.getTransactionId())) {
            throw new InvalidPostingRequestException(
                    "Transaction already exists: " + request.getTransactionId()
            );
        }


        journal = journalService.markProcessing(journal.getId());

        try {
            LedgerEntry debitEntry = createDebitEntry(journal, request);
            LedgerEntry creditEntry = createCreditEntry(journal, request);

            validateDoubleEntry(debitEntry, creditEntry);

            journal = journalService.markSuccess(journal.getId());

            return buildResponse(journal, request);

        } catch (Exception ex) {
            journalService.markFailed(
                    journal.getId()
            );

            throw ex;
        }
    }

    /**
     * ==========================================
     * Validate Incoming Transfer Request
     * ==========================================
     */
    private void validateRequest(PostTransactionRequest request) {
        if (request == null) {
            throw new IllegalArgumentException("Post transaction request cannot be null.");
        }

        if (request.getTransactionId() == null || request.getTransactionId().isBlank()) {
            throw new IllegalArgumentException("Transaction ID is required.");
        }

        if (request.getDestinationAccountNumber() == null || request.getDestinationAccountNumber().isBlank()) {
            throw new IllegalArgumentException("Destination account number is required.");
        }

        if (request.getAmount() == null) {
            throw new IllegalArgumentException("Amount is required.");
        }

        if (request.getAmount().signum() <= 0) {
            throw new IllegalArgumentException("Amount must be greater than zero.");
        }

        if (request.getCurrency() == null) {
            throw new IllegalArgumentException("Currency is required.");
        }

        if (request.getTransactionType() != TransactionType.TRANSFER) {
            throw new IllegalArgumentException("Invalid transaction type for Transfer Posting Strategy.");
        }
    }

    /**
     * ==========================================
     * Create Journal Header
     * ==========================================
     */
    private Journal createJournal(PostTransactionRequest request) {
        log.info("Creating journal for transaction {}", request.getTransactionId());

        Journal journal = Journal.builder()
                .transactionId(request.getTransactionId())
                .transactionType(request.getTransactionType().name())
                .status(JournalStatus.NEW)
                .description(request.getDescription())
                .createdAt(LocalDateTime.now())
                .updatedAt(LocalDateTime.now())
                .build();

        Journal savedJournal = journalService.createJournal(journal);

        log.info("Journal {} created successfully.", savedJournal.getId());

        return savedJournal;
    }

    /**
     * ==========================================
     * Create Debit Ledger Entry
     * ==========================================
     */
    private LedgerEntry createDebitEntry(Journal journal, PostTransactionRequest request) {
        LedgerEntry debitEntry = LedgerEntry.builder()
                .journal(journal)
                .accountNumber(request.getDestinationAccountNumber())
                .entryType("DEBIT")
                .amount(request.getAmount())
                .balanceAfter(BigDecimal.ZERO)   // Temporary
                .currency(request.getCurrency().name())
                .createdAt(LocalDateTime.now())
                .build();

        return ledgerEntryService.createLedgerEntry(debitEntry);
    }

    /**
     * ==========================================
     * Create Credit Ledger Entry
     * ==========================================
     */
    private LedgerEntry createCreditEntry(Journal journal, PostTransactionRequest request) {
        log.info("Creating Credit Ledger Entry...");

        LedgerEntry creditEntry = LedgerEntry.builder()
                .journal(journal)
                .accountNumber(request.getSourceAccountNumber())
                .entryType("CREDIT")
                .amount(request.getAmount())
                .balanceAfter(BigDecimal.ZERO) // Temporary
                .currency(request.getCurrency().name())
                .createdAt(LocalDateTime.now())
                .build();

        LedgerEntry savedEntry = ledgerEntryService.createLedgerEntry(creditEntry);

        log.info("Credit Ledger Entry created successfully.");
        return savedEntry;
    }

    /**
     * ==========================================
     * Validate Double Entry
     * ==========================================
     */
    private void validateDoubleEntry(LedgerEntry debitEntry, LedgerEntry creditEntry) {
        if (debitEntry.getAmount().compareTo(creditEntry.getAmount()) != 0) {
            throw new PostingFailedException(
                    "Ledger is not balanced. Debit and Credit amounts are not equal."
            );
        }

        log.info("Double-entry validation passed.");
    }

    /**
     * ==========================================
     * Build Posting Response
     * ==========================================
     */
    private PostTransactionResponse buildResponse(Journal journal, PostTransactionRequest request) {
        log.info("Building posting response for transaction {}", request.getTransactionId());

        return PostTransactionResponse.builder()
                .transactionId(journal.getTransactionId())
                .message("Transfer transaction posted successfully.")
                .success(true)
                .build();
    }
}