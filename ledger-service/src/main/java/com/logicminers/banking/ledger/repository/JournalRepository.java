package com.logicminers.banking.ledger.repository;

import com.logicminers.banking.ledger.entity.Journal;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface JournalRepository extends JpaRepository<Journal, Long> {

    Optional<Journal> findByTransactionId(String transactionId);

    boolean existsByTransactionId(String transactionId);

    boolean existsByDescription(String description);



}