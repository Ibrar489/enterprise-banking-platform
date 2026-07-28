package com.logicminers.banking.account.client.service;

import com.logicminers.banking.account.client.dto.LedgerPostTransactionRequest;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

@Component
@RequiredArgsConstructor
@Slf4j
public class LedgerClient {

    private final RestClient ledgerRestClient;

    /**
     * ==========================================================
     * Post Transaction To Ledger Service
     * ==========================================================
     */
    public void postTransaction(
            LedgerPostTransactionRequest request
    ) {

        log.info(
                "Calling Ledger Service for transaction {}",
                request.getTransactionId()
        );

        ledgerRestClient
                .post()
                .uri("/api/v1/ledger/post")
                .contentType(MediaType.APPLICATION_JSON)
                .body(request)
                .retrieve()
                .toBodilessEntity();

        log.info(
                "Ledger Service completed transaction {}",
                request.getTransactionId()
        );

    }

}