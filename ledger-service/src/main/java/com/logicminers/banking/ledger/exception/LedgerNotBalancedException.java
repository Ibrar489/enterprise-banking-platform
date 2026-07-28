package com.logicminers.banking.ledger.exception;

public class LedgerNotBalancedException extends RuntimeException {

    public LedgerNotBalancedException() {
        super("Ledger is not balanced. Debit and Credit amounts are not equal.");
    }

    public LedgerNotBalancedException(String message) {
        super(message);
    }
}