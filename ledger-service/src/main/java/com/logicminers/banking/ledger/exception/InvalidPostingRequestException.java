package com.logicminers.banking.ledger.exception;

public class InvalidPostingRequestException extends RuntimeException {

    public InvalidPostingRequestException(String message) {
        super(message);
    }

}