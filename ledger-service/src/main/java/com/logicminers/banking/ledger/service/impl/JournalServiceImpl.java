package com.logicminers.banking.ledger.service.impl;

import com.logicminers.banking.ledger.dto.request.CreateJournalRequest;
import com.logicminers.banking.ledger.dto.response.JournalResponse;
import com.logicminers.banking.ledger.entity.Journal;
import com.logicminers.banking.events.enums.JournalStatus;
import com.logicminers.banking.ledger.exception.JournalCreationException;
import com.logicminers.banking.ledger.mapper.JournalMapper;
import com.logicminers.banking.ledger.repository.JournalRepository;
import com.logicminers.banking.ledger.service.JournalService;
import com.logicminers.banking.ledger.service.generator.TransactionNumberGenerator;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
@Slf4j
@Transactional
public class JournalServiceImpl implements JournalService {

    private final JournalRepository journalRepository;

    private final JournalMapper journalMapper;

    private final TransactionNumberGenerator transactionNumberGenerator;

    @Override
    public JournalResponse createJournal(
            CreateJournalRequest request
    ) {

        log.info("Creating Journal...");

        Journal journal =
                journalMapper.toEntity(request);

        journal.setTransactionId(
                transactionNumberGenerator.generateTransactionNumber()
        );

        journal.setCreatedAt(
                LocalDateTime.now()
        );

        Journal savedJournal;

        try {

            savedJournal =
                    journalRepository.save(journal);

        } catch (Exception ex) {

            log.error(
                    "Failed to create Journal.",
                    ex
            );

            throw new JournalCreationException(
                    "Failed to create journal."
            );

        }

        log.info(
                "Journal created successfully. Transaction Id: {}",
                savedJournal.getTransactionId()
        );

        return journalMapper.toResponse(
                savedJournal
        );

    }

    @Override
    public Journal createJournal(
            Journal journal
    ) {

        // Generate Transaction Number if not already present
        if (journal.getTransactionId() == null ||
                journal.getTransactionId().isBlank()) {

            journal.setTransactionId(
                    transactionNumberGenerator.generateTransactionNumber()
            );
        }

        log.info(
                "Saving Journal Entity for transaction {}",
                journal.getTransactionId()
        );

        journal.setCreatedAt(LocalDateTime.now());
        journal.setUpdatedAt(LocalDateTime.now());

        try {

            return journalRepository.save(journal);

        } catch (Exception ex) {

            log.error(
                    "Failed to save Journal Entity.",
                    ex
            );

            throw new JournalCreationException(
                    "Failed to save journal."
            );

        }

    }


    @Override
    public boolean existsByTransactionId(
            String transactionId
    ) {

        return journalRepository
                .findByTransactionId(transactionId)
                .isPresent();

    }

    @Override
    public Journal getByTransactionId(
            String transactionId
    ) {

        return journalRepository
                .findByTransactionId(transactionId)
                .orElseThrow(() ->
                        new JournalCreationException(
                                "Transaction not found."
                        )
                );

    }

    @Override
    public Journal updateStatus(
            Long journalId,
            JournalStatus status
    ) {

        Journal journal =
                journalRepository.findById(journalId)
                        .orElseThrow(() ->
                                new JournalCreationException(
                                        "Journal not found."
                                )
                        );

        journal.setStatus(status);

        journal.setUpdatedAt(LocalDateTime.now());

        Journal savedJournal =
                journalRepository.save(journal);

        log.info(
                "Journal {} status updated to {}",
                journalId,
                status
        );

        return savedJournal;
    }
    @Override
    public Journal markProcessing(
            Long journalId
    ) {

        return updateStatus(
                journalId,
                JournalStatus.PROCESSING
        );
    }

    @Override
    public Journal markSuccess(
            Long journalId
    ) {

        return updateStatus(
                journalId,
                JournalStatus.SUCCESS
        );
    }

    @Override
    public Journal markFailed(
            Long journalId
    ) {

        return updateStatus(
                journalId,
                JournalStatus.FAILED
        );
    }

    @Override
    public boolean existsReversal(
            String originalTransactionId
    ) {

        return journalRepository.existsByDescription(
                "REVERSAL : " + originalTransactionId
        );

    }





}