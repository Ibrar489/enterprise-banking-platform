package com.logicminers.banking.account.service.ledger;

import com.logicminers.banking.ledger.LedgerTransactionPostedEvent;

public interface LedgerPostingHandler {

    void handle(
            LedgerTransactionPostedEvent event
    );

}