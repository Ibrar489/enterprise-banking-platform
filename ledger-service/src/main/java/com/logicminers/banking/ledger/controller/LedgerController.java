package com.logicminers.banking.ledger.controller;


import com.logicminers.banking.ledger.dto.request.PostTransactionRequest;
import com.logicminers.banking.ledger.dto.request.ReversalRequest;
import com.logicminers.banking.ledger.dto.response.HistoryResponse;
import com.logicminers.banking.ledger.dto.response.PostTransactionResponse;
import com.logicminers.banking.ledger.dto.response.ReversalResponse;
import com.logicminers.banking.ledger.service.LedgerService;
import com.logicminers.banking.ledger.service.PostingEngine;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.logicminers.banking.ledger.service.LedgerHistoryService;
import com.logicminers.banking.ledger.dto.response.HistoryResponse;

import java.time.LocalDate;
import java.util.List;

@RestController
@Slf4j
@RequestMapping("/api/v1/ledger")
@RequiredArgsConstructor
public class LedgerController {
    private final LedgerService ledgerService;


    private final PostingEngine postingEngine;
    private final LedgerHistoryService ledgerHistoryService;

    @PostMapping("/post")
    public ResponseEntity<PostTransactionResponse> postTransaction(@RequestBody @Valid PostTransactionRequest request) {
        log.info("postTransaction ,{}", request.getTransactionId());

        PostTransactionResponse response = ledgerService.postTransaction(request);

        return ResponseEntity.ok(response);
    }


    /**
     * ==========================================
     * Reverse Transaction
     * ==========================================
     */
    @PostMapping("/reversal"    )
    public ResponseEntity<ReversalResponse> reverseTransaction(
            @RequestBody ReversalRequest request
    ) {

        ReversalResponse response =
                postingEngine.reverseTransaction(request);

        return ResponseEntity.ok(response);
    }

    @GetMapping("/history/{accountNumber}")
    public ResponseEntity<List<HistoryResponse>> getHistory(
            @PathVariable String accountNumber
    ) {

        return ResponseEntity.ok(
                ledgerHistoryService.getHistory(
                        accountNumber
                )
        );

    }

    @GetMapping("/statement/{accountNumber}")
    public ResponseEntity<List<HistoryResponse>> getStatement(

            @PathVariable
            String accountNumber,

            @RequestParam
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
            LocalDate from,

            @RequestParam
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
            LocalDate to

    ) {

        return ResponseEntity.ok(

                ledgerHistoryService.getStatement(
                        accountNumber,
                        from,
                        to
                )

        );

    }


}
