package com.logicminers.banking.ledger.service.generator.impl;

import com.logicminers.banking.ledger.service.generator.TransactionNumberGenerator;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class TransactionNumberGeneratorImpl implements TransactionNumberGenerator {

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public String generateTransactionNumber() {

        Long nextValue = ((Number) entityManager
                .createNativeQuery("SELECT nextval('ledger_transaction_sequence')")
                .getSingleResult())
                .longValue();

        return String.format("TXN%09d", nextValue);
    }
}