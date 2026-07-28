package com.logicminers.banking.ledger.repository;

import com.logicminers.banking.ledger.entity.LedgerEntry;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

public interface LedgerEntryRepository extends JpaRepository<LedgerEntry, Long> {

    List<LedgerEntry> findByAccountNumber(String accountNumber);

    List<LedgerEntry> findByJournalId(Long journalId);

    List<LedgerEntry> findByAccountNumberOrderByCreatedAtDesc(String accountNumber);

    List<LedgerEntry> findByAccountNumberAndCreatedAtBetweenOrderByCreatedAtDesc(
            String accountNumber,
            LocalDateTime from,
            LocalDateTime to
    );
}