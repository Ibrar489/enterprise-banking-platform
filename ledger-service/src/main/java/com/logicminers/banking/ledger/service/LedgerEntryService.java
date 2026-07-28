package com.logicminers.banking.ledger.service;

import com.logicminers.banking.ledger.dto.request.CreateLedgerEntryRequest;
import com.logicminers.banking.ledger.dto.response.LedgerEntryResponse;
import com.logicminers.banking.ledger.entity.LedgerEntry;

import java.util.List;

public interface LedgerEntryService {

    LedgerEntryResponse createLedgerEntry(
            CreateLedgerEntryRequest request
    );

    LedgerEntry createLedgerEntry(
            LedgerEntry ledgerEntry
    );
    List<LedgerEntry> getByJournalId(Long journalId);

}