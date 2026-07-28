package com.logicminers.banking.ledger.service;

import com.logicminers.banking.ledger.dto.request.PostTransactionRequest;
import com.logicminers.banking.ledger.dto.response.PostTransactionResponse;

public interface LedgerService {

    PostTransactionResponse postTransaction(
            PostTransactionRequest request
    );

}