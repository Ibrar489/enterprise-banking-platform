package com.logicminers.banking.ledger.service.impl;

import com.logicminers.banking.ledger.dto.request.PostTransactionRequest;
import com.logicminers.banking.ledger.dto.response.PostTransactionResponse;
import com.logicminers.banking.ledger.service.LedgerService;
import com.logicminers.banking.ledger.service.PostingEngine;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class LedgerServiceImpl implements LedgerService {

    private final PostingEngine postingEngine;

    @Override
    public PostTransactionResponse postTransaction(
            PostTransactionRequest request
    ) {

        log.info(
                "Ledger Service received transaction {}",
                request.getTransactionId()
        );

        return postingEngine.postTransaction(
                request
        );

    }

}