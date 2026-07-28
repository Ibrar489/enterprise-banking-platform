package com.logicminers.banking.account.service.generator;

import com.logicminers.banking.account.entity.AccountSequence;
import com.logicminers.banking.account.repository.AccountSequenceRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AccountNumberGenerator {

    // Repository used to read and update the account sequence table.
    private final AccountSequenceRepository accountSequenceRepository;

    @Transactional
    public String generateAccountNumber() {

        // Step 1: Read the sequence row and lock it to prevent
        // concurrent requests from generating duplicate account numbers.
        AccountSequence sequence = accountSequenceRepository
                .findSequenceForUpdate()
                .orElseThrow(() ->
                        new RuntimeException("Account sequence not found"));

        // Step 2: Store the current account number.
        Long currentNumber = sequence.getNextAccountNumber();

        // Step 3: Increment the sequence for the next customer.
        sequence.setNextAccountNumber(currentNumber + 1);

        // Step 4: Persist the updated sequence.
        accountSequenceRepository.save(sequence);

        // Step 5: Return the current account number to the caller.
        return String.valueOf(currentNumber);
    }
}