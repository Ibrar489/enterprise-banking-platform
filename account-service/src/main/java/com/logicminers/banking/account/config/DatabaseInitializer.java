package com.logicminers.banking.account.config;

import com.logicminers.banking.account.entity.AccountSequence;
import com.logicminers.banking.account.repository.AccountSequenceRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RequiredArgsConstructor
public class DatabaseInitializer implements CommandLineRunner {

    private final AccountSequenceRepository accountSequenceRepository;

    @Override
    public void run(String... args) {

        log.info("Checking Account Sequence initialization...");

        // ===============================================
        // Check whether the sequence row already exists.
        // ===============================================
        if (accountSequenceRepository.existsById(1L)) {

            log.info("Account Sequence already initialized.");

            return;
        }

        // ===============================================
        // Create the very first sequence row.
        // ===============================================
        AccountSequence sequence = AccountSequence.builder()
                .id(1L)
                .nextAccountNumber(100000000001L)
                .build();

        accountSequenceRepository.save(sequence);

        log.info("Account Sequence initialized successfully.");
    }
}