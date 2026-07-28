package com.logicminers.banking.ledger.service.posting;

import com.logicminers.banking.ledger.dto.request.PostTransactionRequest;
import com.logicminers.banking.ledger.dto.response.PostTransactionResponse;
import com.logicminers.banking.ledger.entity.Journal;
import com.logicminers.banking.ledger.enums.TransactionType;

public interface PostingStrategy {

    TransactionType getTransactionType();

    PostTransactionResponse post(
            Journal journal,
            PostTransactionRequest request
    );

}