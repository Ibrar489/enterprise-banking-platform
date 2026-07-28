package com.logicminers.banking.ledger.exception;

import com.logicminers.banking.ledger.enums.TransactionType;

public class UnsupportedTransactionTypeException
        extends RuntimeException {

    public UnsupportedTransactionTypeException(
            com.logicminers.banking.ledger.enums.TransactionType transactionType
    ) {
        super("Unsupported transaction type : " + transactionType);
    }

}