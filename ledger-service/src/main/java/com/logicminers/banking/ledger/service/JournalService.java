package com.logicminers.banking.ledger.service;

import com.logicminers.banking.ledger.dto.request.CreateJournalRequest;
import com.logicminers.banking.ledger.dto.response.JournalResponse;
import com.logicminers.banking.ledger.entity.Journal;
import com.logicminers.banking.events.enums.JournalStatus;

public interface JournalService {

    JournalResponse createJournal(
            CreateJournalRequest request
    );

    Journal createJournal(
            Journal journal
    );

    boolean existsByTransactionId(
            String transactionId
    );

    Journal getByTransactionId(
            String transactionId
    );

    Journal updateStatus(
            Long journalId,
            JournalStatus status
    );

    Journal markProcessing(
            Long journalId
    );

    Journal markSuccess(
            Long journalId
    );

    Journal markFailed(
            Long journalId
    );

    boolean existsReversal(String transactionId);


}