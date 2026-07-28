package com.logicminers.banking.ledger.service;

import com.logicminers.banking.ledger.dto.response.HistoryResponse;

import java.time.LocalDate;
import java.util.List;

public interface LedgerHistoryService {

    List<HistoryResponse> getHistory(
            String accountNumber
    );
    List<HistoryResponse> getStatement(
            String accountNumber,
            LocalDate from,
            LocalDate to
    );


}