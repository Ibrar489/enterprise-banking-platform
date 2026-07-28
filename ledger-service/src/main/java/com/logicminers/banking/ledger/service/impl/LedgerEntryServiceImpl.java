package com.logicminers.banking.ledger.service.impl;

import com.logicminers.banking.ledger.dto.request.CreateLedgerEntryRequest;
import com.logicminers.banking.ledger.dto.response.LedgerEntryResponse;
import com.logicminers.banking.ledger.entity.LedgerEntry;
import com.logicminers.banking.ledger.exception.LedgerEntryCreationException;
import com.logicminers.banking.ledger.mapper.LedgerEntryMapper;
import com.logicminers.banking.ledger.repository.LedgerEntryRepository;
import com.logicminers.banking.ledger.service.LedgerEntryService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
@Transactional
public class LedgerEntryServiceImpl implements LedgerEntryService {

    private final LedgerEntryRepository ledgerEntryRepository;

    private final LedgerEntryMapper ledgerEntryMapper;

    @Override
    public LedgerEntryResponse createLedgerEntry(
            CreateLedgerEntryRequest request
    ) {

        log.info(
                "Creating Ledger Entry for account {}",
                request.getAccountNumber()
        );

        LedgerEntry ledgerEntry =
                ledgerEntryMapper.toEntity(request);

        ledgerEntry.setCreatedAt(
                LocalDateTime.now()
        );

        LedgerEntry savedEntry;

        try {

            savedEntry =
                    ledgerEntryRepository.save(
                            ledgerEntry
                    );

        } catch (Exception ex) {

            log.error(
                    "Failed to create Ledger Entry.",
                    ex
            );

            throw new LedgerEntryCreationException(
                    "Failed to create ledger entry."
            );

        }

        log.info(
                "Ledger Entry created successfully. Id: {}",
                savedEntry.getId()
        );

        return ledgerEntryMapper.toResponse(
                savedEntry
        );

    }

    @Override
    public LedgerEntry createLedgerEntry(
            LedgerEntry ledgerEntry
    ) {

        log.info(
                "Saving Ledger Entry Entity for account {}",
                ledgerEntry.getAccountNumber()
        );

        try {

            return ledgerEntryRepository.save(
                    ledgerEntry
            );

        } catch (Exception ex) {

            log.error(
                    "Failed to save Ledger Entry Entity.",
                    ex
            );

            throw new LedgerEntryCreationException(
                    "Failed to save ledger entry."
            );

        }

    }

    @Override
    public List<LedgerEntry> getByJournalId(
            Long journalId
    ) {

        log.info(
                "Fetching Ledger Entries for Journal {}",
                journalId
        );

        return ledgerEntryRepository.findByJournalId(
                journalId
        );

    }

}