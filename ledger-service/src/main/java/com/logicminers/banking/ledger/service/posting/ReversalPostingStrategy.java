package com.logicminers.banking.ledger.service.posting;

import com.logicminers.banking.events.enums.JournalStatus;
import com.logicminers.banking.ledger.dto.request.PostTransactionRequest;
import com.logicminers.banking.ledger.dto.response.PostTransactionResponse;
import com.logicminers.banking.ledger.entity.Journal;
import com.logicminers.banking.ledger.entity.LedgerEntry;
import com.logicminers.banking.ledger.enums.TransactionType;
import com.logicminers.banking.ledger.exception.InvalidPostingRequestException;
import com.logicminers.banking.ledger.exception.PostingFailedException;
import com.logicminers.banking.ledger.service.LedgerEntryService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Component
@RequiredArgsConstructor
@Slf4j
public class ReversalPostingStrategy implements PostingStrategy {

    private final LedgerEntryService ledgerEntryService;

    @Override
    public TransactionType getTransactionType() {
        return TransactionType.REVERSAL;
    }

    @Override
    public PostTransactionResponse post(
            Journal journal,
            PostTransactionRequest request
    ) {

        validateRequest(request);

        LedgerEntry debitEntry =
                createDebitEntry(journal, request);

        LedgerEntry creditEntry =
                createCreditEntry(journal, request);

        validateDoubleEntry(
                debitEntry,
                creditEntry
        );

        return buildResponse(
                journal,
                request
        );
    }

    private void validateRequest(PostTransactionRequest request) {

        if (request == null) {
            throw new InvalidPostingRequestException("Request cannot be null.");
        }

        if (request.getAmount() == null ||
                request.getAmount().signum() <= 0) {
            throw new InvalidPostingRequestException("Invalid amount.");
        }

        if (request.getDestinationAccountNumber() == null ||
                request.getDestinationAccountNumber().isBlank()) {
            throw new InvalidPostingRequestException("Destination account required.");
        }

        if (request.getTransactionType() != TransactionType.REVERSAL) {
            throw new InvalidPostingRequestException("Invalid transaction type.");
        }
    }

    private LedgerEntry createDebitEntry(
            Journal journal,
            PostTransactionRequest request
    ) {

        return ledgerEntryService.createLedgerEntry(

                LedgerEntry.builder()
                        .journal(journal)
                        .accountNumber("CASH_GL_ACCOUNT")
                        .entryType("DEBIT")
                        .amount(request.getAmount())
                        .balanceAfter(BigDecimal.ZERO)
                        .currency(request.getCurrency().name())
                        .createdAt(LocalDateTime.now())
                        .build()

        );

    }

    private LedgerEntry createCreditEntry(
            Journal journal,
            PostTransactionRequest request
    ) {

        return ledgerEntryService.createLedgerEntry(

                LedgerEntry.builder()
                        .journal(journal)
                        .accountNumber(request.getDestinationAccountNumber())
                        .entryType("CREDIT")
                        .amount(request.getAmount())
                        .balanceAfter(BigDecimal.ZERO)
                        .currency(request.getCurrency().name())
                        .createdAt(LocalDateTime.now())
                        .build()

        );

    }

    private void validateDoubleEntry(
            LedgerEntry debit,
            LedgerEntry credit
    ) {

        if (debit.getAmount().compareTo(credit.getAmount()) != 0) {

            throw new PostingFailedException(
                    "Debit and Credit are not balanced."
            );

        }

    }

    private PostTransactionResponse buildResponse(
            Journal journal,
            PostTransactionRequest request
    ) {

        return PostTransactionResponse.builder()
                .transactionId(journal.getTransactionId())
                .success(true)
                .message("Transaction reversed successfully.")
                .build();

    }

}