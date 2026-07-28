package com.logicminers.banking.ledger.exception;

public class PostingFailedException extends RuntimeException {

    public PostingFailedException(String message) {
        super(message);
    }

}