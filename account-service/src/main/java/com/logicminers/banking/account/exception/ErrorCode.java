package com.logicminers.banking.account.exception;

import org.springframework.http.HttpStatus;

public enum ErrorCode {

    ACCOUNT_NOT_FOUND(
            HttpStatus.NOT_FOUND,
            "ACC-404",
            "Account not found"
    ),

    ACCOUNT_ALREADY_EXISTS(
            HttpStatus.CONFLICT,
            "ACC-409",
            "Account already exists"
    ),

    INVALID_INITIAL_DEPOSIT(
            HttpStatus.BAD_REQUEST,
            "ACC-400",
            "Invalid initial deposit"
    ),

    INVALID_CUSTOMER_ID(
            HttpStatus.BAD_REQUEST,
            "ACC-401",
            "Customer ID is required"
    ),

    NO_ACCOUNTS_FOUND(
            HttpStatus.NOT_FOUND,
            "ACC-402",
            "No accounts found for this customer"
    ),

    ACCOUNT_ALREADY_FROZEN(
            HttpStatus.CONFLICT,
            "ACC-410",
            "Account is already frozen"
    ),

    ACCOUNT_ALREADY_BLOCKED(
            HttpStatus.CONFLICT,
            "ACC-411",
            "Account is blocked"
    ),

    ACCOUNT_ALREADY_CLOSED(
            HttpStatus.CONFLICT,
            "ACC-412",
            "Account is closed"
    ),

    ACCOUNT_NOT_FROZEN(
            HttpStatus.CONFLICT,
            "ACC-413",
            "Account is not frozen"
    ),

    INVALID_DEPOSIT_AMOUNT(
            HttpStatus.BAD_REQUEST,
            "ACC-400",
            "Deposit amount must be greater than zero"
    ),

    ACCOUNT_NOT_ACTIVE(
            HttpStatus.BAD_REQUEST,
            "ACC-401",
            "Account is not active"
    ),

    INVALID_WITHDRAW_AMOUNT(
            HttpStatus.BAD_REQUEST,
            "ACC-409",
            "Invalid withdrawal amount"
    ),

    INSUFFICIENT_BALANCE(
            HttpStatus.BAD_REQUEST,
            "ACC-410",
            "Insufficient account balance"
    ),

    INVALID_TRANSFER_AMOUNT(
            HttpStatus.BAD_REQUEST,
            "ACC-012",
            "Transfer amount must be greater than zero"
    ),

    SAME_ACCOUNT_TRANSFER(
            HttpStatus.BAD_REQUEST,
            "ACC-015",
            "Source and target account cannot be the same"
    ),

    TARGET_ACCOUNT_NOT_FOUND(
            HttpStatus.NOT_FOUND,
            "ACC-016",
            "Target account not found"
    ),

    ACCOUNT_BALANCE_NOT_ZERO(
            HttpStatus.BAD_REQUEST,
            "ACC-018",
            "Account balance must be zero before closing"
    ),

    OPTIMISTIC_LOCK_FAILURE(
            HttpStatus.CONFLICT,
            "ACC-019",
            "The account was modified by another transaction. Please retry."
    ),

    INTERNAL_SERVER_ERROR(
            HttpStatus.INTERNAL_SERVER_ERROR,
            "ACC-500",
            "Internal server error"
    );

    private final HttpStatus status;
    private final String code;
    private final String message;

    ErrorCode(
            HttpStatus status,
            String code,
            String message
    ) {
        this.status = status;
        this.code = code;
        this.message = message;
    }

    public HttpStatus getStatus() {
        return status;
    }

    public String getCode() {
        return code;
    }

    public String getMessage() {
        return message;
    }
}