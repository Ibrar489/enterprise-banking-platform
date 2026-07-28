package com.logicminers.banking.account.service.impl;

import com.logicminers.banking.account.client.dto.LedgerPostTransactionRequest;
import com.logicminers.banking.account.client.service.LedgerClient;
import com.logicminers.banking.account.dto.request.*;
import com.logicminers.banking.account.dto.response.*;

import com.logicminers.banking.account.entity.Account;
import com.logicminers.banking.account.enums.AccountStatus;
import com.logicminers.banking.account.exception.ApiException;
import com.logicminers.banking.account.exception.ErrorCode;

import com.logicminers.banking.account.kafka.producer.AccountEventProducer;
import com.logicminers.banking.account.repository.AccountRepository;
import com.logicminers.banking.account.service.AccountService;
import com.logicminers.banking.account.service.generator.AccountNumberGenerator;
import com.logicminers.banking.account.service.generator.IBANGenerator;
import com.logicminers.banking.account.specification.AccountSpecification;

import com.logicminers.banking.events.enums.EventType;

import com.logicminers.banking.events.account.AccountCreatedEvent;
import com.logicminers.banking.events.account.MoneyDepositedEvent;
import com.logicminers.banking.events.account.MoneyWithdrawnEvent;
import com.logicminers.banking.events.account.MoneyTransferredEvent;
import com.logicminers.banking.events.account.AccountFrozenEvent;
import com.logicminers.banking.events.account.AccountUnfrozenEvent;
import com.logicminers.banking.events.account.AccountBlockedEvent;
import com.logicminers.banking.events.account.AccountClosedEvent;

import com.logicminers.banking.events.enums.TransactionType;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;


@Service
@RequiredArgsConstructor
@Slf4j
public class AccountServiceImpl implements AccountService {


    private final AccountRepository accountRepository;

    private final AccountNumberGenerator accountNumberGenerator;

    private final IBANGenerator ibanGenerator;

    private final AccountEventProducer accountEventProducer;
    private final LedgerClient ledgerClient;


    @Override
    public CreateAccountResponse createAccount(
            CreateAccountRequest request
    ) {


        log.info(
                "Starting account creation for customer: {}",
                request.getCustomerId()
        );


        validateCreateAccount(request);


        String accountNumber =
                accountNumberGenerator.generateAccountNumber();


        log.debug(
                "Generated account number: {}",
                accountNumber
        );


        String iban =
                ibanGenerator.generateIBAN(accountNumber);


        log.debug(
                "Generated IBAN: {}",
                iban
        );


        Account account =
                buildAccount(
                        request,
                        accountNumber,
                        iban
                );


        Account savedAccount =
                saveAccount(account);



        log.info(
                "Account created successfully. Account Number: {}",
                savedAccount.getAccountNumber()
        );



        AccountCreatedEvent event =
                AccountCreatedEvent.builder()

                        .eventId(UUID.randomUUID())

                        .eventType(
                                EventType.ACCOUNT_CREATED
                        )

                        .occurredAt(
                                LocalDateTime.now()
                        )

                        .customerId(
                                savedAccount
                                        .getCustomerId()
                                        .toString()
                        )

                        .customerName("")

                        .accountNumber(
                                savedAccount.getAccountNumber()
                        )

                        .iban(
                                savedAccount.getIban()
                        )


                        .accountType(
                                com.logicminers.banking.events.enums.AccountType
                                        .valueOf(
                                                savedAccount
                                                        .getAccountType()
                                                        .name()
                                        )
                        )


                        .currency(
                                com.logicminers.banking.events.enums.Currency
                                        .valueOf(
                                                savedAccount
                                                        .getCurrency()
                                                        .name()
                                        )
                        )


                        .status(
                                com.logicminers.banking.events.enums.AccountStatus
                                        .valueOf(
                                                savedAccount
                                                        .getStatus()
                                                        .name()
                                        )
                        )

                        .build();



        accountEventProducer
                .publishAccountCreated(event);



        return buildResponse(savedAccount);

    }



    private Account buildAccount(
            CreateAccountRequest request,
            String accountNumber,
            String iban
    ) {


        Account account = new Account();


        account.setCustomerId(
                request.getCustomerId()
        );


        account.setAccountType(
                request.getAccountType()
        );


        account.setCurrency(
                request.getCurrency()
        );


        account.setStatus(
                AccountStatus.ACTIVE
        );


        account.setAccountNumber(
                accountNumber
        );


        account.setIban(
                iban
        );


        account.setBalance(
                request.getInitialDeposit()
        );


        return account;

    }



    private Account saveAccount(
            Account account
    ) {

        return accountRepository.save(account);

    }



    private CreateAccountResponse buildResponse(
            Account account
    ) {


        return CreateAccountResponse.builder()

                .accountNumber(
                        account.getAccountNumber()
                )

                .iban(
                        account.getIban()
                )

                .message(
                        "Account created successfully"
                )

                .build();

    }



    private void validateCreateAccount(
            CreateAccountRequest request
    ) {


        if(request.getInitialDeposit().signum() <= 0){

            throw new ApiException(
                    ErrorCode.INVALID_INITIAL_DEPOSIT
            );

        }

    }



    @Override
    public GetAccountResponse getAccountByAccountNumber(
            String accountNumber
    ) {


        log.info(
                "Fetching account {}",
                accountNumber
        );


        Account account =
                accountRepository
                        .findByAccountNumber(accountNumber)
                        .orElseThrow(
                                () -> new ApiException(
                                        ErrorCode.ACCOUNT_NOT_FOUND
                                )
                        );


        return buildGetResponse(account);

    }



    private GetAccountResponse buildGetResponse(
            Account account
    ) {


        return GetAccountResponse.builder()

                .accountNumber(
                        account.getAccountNumber()
                )

                .iban(
                        account.getIban()
                )

                .customerId(
                        account.getCustomerId()
                )

                .accountType(
                        account.getAccountType()
                )

                .currency(
                        account.getCurrency()
                )

                .balance(
                        account.getBalance()
                )

                .status(
                        account.getStatus()
                )

                .build();

    }

    @Override
    public List<AccountResponse> findByCustomerId(UUID customerId) {

        log.info(
                "Fetching accounts for customer: {}",
                customerId
        );

        validateCustomerId(customerId);


        List<Account> accounts =
                accountRepository.findByCustomerId(customerId);


        if(accounts.isEmpty()) {

            log.warn(
                    "No accounts found for customer: {}",
                    customerId
            );


            throw new ApiException(
                    ErrorCode.ACCOUNT_NOT_FOUND
            );
        }


        return accounts.stream()
                .map(this::mapToAccountResponse)
                .toList();

    }



    private void validateCustomerId(UUID customerId) {

        if(customerId == null){

            throw new ApiException(
                    ErrorCode.NO_ACCOUNTS_FOUND
            );

        }

    }



    private AccountResponse mapToAccountResponse(
            Account account
    ){

        return AccountResponse.builder()

                .accountNumber(
                        account.getAccountNumber()
                )

                .iban(
                        account.getIban()
                )

                .accountType(
                        account.getAccountType()
                )

                .currency(
                        account.getCurrency()
                )

                .balance(
                        account.getBalance()
                )

                .status(
                        account.getStatus()
                )

                .build();

    }




    @Override
    public AccountStatusResponse freezeAccount(
            String accountNumber
    ) {


        Account account =
                findAccountByAccountNumber(accountNumber);


        validateFreezeAccount(account);


        account.setStatus(
                AccountStatus.FROZEN
        );


        Account updatedAccount =
                saveAccount(account);



        AccountFrozenEvent event =
                AccountFrozenEvent.builder()

                        .eventId(
                                UUID.randomUUID()
                        )

                        .eventType(
                                EventType.ACCOUNT_FROZEN
                        )


                        .accountNumber(
                                updatedAccount.getAccountNumber()
                        )


                        .customerId(
                                updatedAccount
                                        .getCustomerId()
                                        .toString()
                        )


                        .status(
                                com.logicminers.banking.events.enums.AccountStatus
                                        .valueOf(
                                                updatedAccount
                                                        .getStatus()
                                                        .name()
                                        )
                        )


                        .occurredAt(
                                LocalDateTime.now()
                        )

                        .build();



        accountEventProducer
                .publishAccountFrozen(event);



        return buildStatusResponse(
                updatedAccount,
                "Account frozen successfully"
        );

    }





    private void validateFreezeAccount(
            Account account
    ){

        if(account.getStatus() == AccountStatus.FROZEN){

            throw new ApiException(
                    ErrorCode.ACCOUNT_ALREADY_FROZEN
            );

        }


        if(account.getStatus() == AccountStatus.BLOCKED){

            throw new ApiException(
                    ErrorCode.ACCOUNT_ALREADY_BLOCKED
            );

        }


        if(account.getStatus() == AccountStatus.CLOSED){

            throw new ApiException(
                    ErrorCode.ACCOUNT_ALREADY_CLOSED
            );

        }

    }




    @Override
    public AccountStatusResponse unfreezeAccount(
            String accountNumber
    ){


        Account account =
                findAccountByAccountNumber(accountNumber);



        validateUnfreezeAccount(account);



        account.setStatus(
                AccountStatus.ACTIVE
        );


        Account updatedAccount =
                saveAccount(account);



        AccountUnfrozenEvent event =
                AccountUnfrozenEvent.builder()

                        .eventId(
                                UUID.randomUUID()
                        )


                        .eventType(
                                EventType.ACCOUNT_UNFROZEN
                        )


                        .accountNumber(
                                updatedAccount.getAccountNumber()
                        )


                        .customerId(
                                updatedAccount
                                        .getCustomerId()
                                        .toString()
                        )


                        .status(
                                com.logicminers.banking.events.enums.AccountStatus
                                        .valueOf(
                                                updatedAccount
                                                        .getStatus()
                                                        .name()
                                        )
                        )


                        .occurredAt(
                                LocalDateTime.now()
                        )


                        .build();



        accountEventProducer
                .publishAccountUnfrozen(event);



        return buildStatusResponse(
                updatedAccount,
                "Account unfrozen successfully"
        );

    }





    private void validateUnfreezeAccount(
            Account account
    ){


        if(account.getStatus() == AccountStatus.ACTIVE){

            throw new ApiException(
                    ErrorCode.ACCOUNT_NOT_FROZEN
            );

        }


        if(account.getStatus() == AccountStatus.BLOCKED){

            throw new ApiException(
                    ErrorCode.ACCOUNT_ALREADY_BLOCKED
            );

        }


        if(account.getStatus() == AccountStatus.CLOSED){

            throw new ApiException(
                    ErrorCode.ACCOUNT_ALREADY_CLOSED
            );

        }

    }





    @Override
    public AccountStatusResponse blockAccount(
            String accountNumber
    ){


        Account account =
                findAccountByAccountNumber(accountNumber);



        validateBlockAccount(account);



        account.setStatus(
                AccountStatus.BLOCKED
        );



        Account updatedAccount =
                saveAccount(account);




        AccountBlockedEvent event =
                AccountBlockedEvent.builder()

                        .eventId(
                                UUID.randomUUID()
                        )


                        .eventType(
                                EventType.ACCOUNT_BLOCKED
                        )


                        .accountNumber(
                                updatedAccount.getAccountNumber()
                        )


                        .customerId(
                                updatedAccount
                                        .getCustomerId()
                                        .toString()
                        )


                        .status(
                                com.logicminers.banking.events.enums.AccountStatus
                                        .valueOf(
                                                updatedAccount
                                                        .getStatus()
                                                        .name()
                                        )
                        )


                        .occurredAt(
                                LocalDateTime.now()
                        )


                        .build();



        accountEventProducer
                .publishAccountBlocked(event);



        return buildStatusResponse(
                updatedAccount,
                "Account blocked successfully"
        );

    }
    private void validateBlockAccount(Account account) {

        if (account.getStatus() == AccountStatus.BLOCKED) {

            throw new ApiException(
                    ErrorCode.ACCOUNT_ALREADY_BLOCKED
            );
        }


        if (account.getStatus() == AccountStatus.CLOSED) {

            throw new ApiException(
                    ErrorCode.ACCOUNT_ALREADY_CLOSED
            );
        }


        if (account.getStatus() == AccountStatus.FROZEN) {

            throw new ApiException(
                    ErrorCode.ACCOUNT_ALREADY_FROZEN
            );
        }

    }



    private Account findAccountByAccountNumber(
            String accountNumber
    ) {

        return accountRepository
                .findByAccountNumber(accountNumber)
                .orElseThrow(
                        () -> new ApiException(
                                ErrorCode.ACCOUNT_NOT_FOUND
                        )
                );

    }



    @Override
    public UpdateAccountResponse updateAccount(
            String accountNumber,
            UpdateAccountRequest request
    ) {


        Account account =
                findAccountByAccountNumber(accountNumber);


        account.setAccountType(
                request.getAccountType()
        );


        account.setCurrency(
                request.getCurrency()
        );


        Account updatedAccount =
                saveAccount(account);



        return UpdateAccountResponse.builder()

                .accountNumber(
                        updatedAccount.getAccountNumber()
                )

                .iban(
                        updatedAccount.getIban()
                )

                .accountType(
                        updatedAccount.getAccountType()
                )

                .currency(
                        updatedAccount.getCurrency()
                )

                .status(
                        updatedAccount.getStatus()
                )

                .message(
                        "Account updated successfully"
                )

                .build();

    }





    @Override
    public DepositResponse deposit(String accountNumber, DepositRequest request) {

        // ==========================================================
        // Find Account
        // ==========================================================
        Account account = findAccountByAccountNumber(accountNumber);

        // ==========================================================
        // Validate Deposit
        // ==========================================================
        validateDeposit(account, request);

        // ==========================================================
        // Build Ledger Request
        // ==========================================================
        LedgerPostTransactionRequest ledgerRequest = LedgerPostTransactionRequest.builder()
                .transactionId(UUID.randomUUID().toString())
                .transactionType(TransactionType.DEPOSIT)
                .destinationAccountNumber(account.getAccountNumber())
                .amount(request.getAmount())
                .currency(com.logicminers.banking.events.enums.Currency.valueOf(account.getCurrency().name()))
                .description("Cash Deposit")
                .build();

        // ==========================================================
        // Call Ledger Service
        // ==========================================================
        ledgerClient.postTransaction(ledgerRequest);

        // ==========================================================
        // Response
        // ==========================================================
        return DepositResponse.builder()
                .accountNumber(account.getAccountNumber())
                .previousBalance(account.getBalance())
                .depositedAmount(request.getAmount())
                .currentBalance(account.getBalance())
                .message("Deposit request submitted successfully. Waiting for Ledger posting.")
                .build();
    }





    private void validateDeposit(
            Account account,
            DepositRequest request
    ) {


        if(request.getAmount().signum() <= 0){

            throw new ApiException(
                    ErrorCode.INVALID_DEPOSIT_AMOUNT
            );

        }


        if(account.getStatus() != AccountStatus.ACTIVE){

            throw new ApiException(
                    ErrorCode.ACCOUNT_NOT_ACTIVE
            );

        }

    }





    @Override
    public WithdrawResponse withdraw(
            String accountNumber,
            WithdrawRequest request
    ) {


        Account account =
                findAccountByAccountNumber(accountNumber);



        validateWithdraw(
                account,
                request
        );



        BigDecimal previousBalance =
                account.getBalance();



        account.setBalance(
                previousBalance.subtract(
                        request.getAmount()
                )
        );



        Account savedAccount =
                saveAccount(account);


// ==========================================
// Post Transaction To Ledger Service
// ==========================================

        LedgerPostTransactionRequest ledgerRequest =
                LedgerPostTransactionRequest.builder()

                        .transactionId(
                                UUID.randomUUID().toString()
                        )

                        .transactionType(
                                com.logicminers.banking.events.enums.TransactionType.WITHDRAW
                        )

                        .sourceAccountNumber(
                                savedAccount.getAccountNumber()
                        )

                        .destinationAccountNumber(
                                "CASH_GL_ACCOUNT"
                        )

                        .amount(
                                request.getAmount()
                        )

                        .currency(
                                com.logicminers.banking.events.enums.Currency.valueOf(
                                        savedAccount.getCurrency().name()
                                )
                        )

                        .description(
                                "Cash Withdrawal"
                        )

                        .build();

        ledgerClient.postTransaction(
                ledgerRequest
        );




        MoneyWithdrawnEvent event =
                MoneyWithdrawnEvent.builder()

                        .eventId(
                                UUID.randomUUID()
                        )

                        .eventType(
                                EventType.MONEY_WITHDRAWN
                        )


                        .accountNumber(
                                savedAccount.getAccountNumber()
                        )


                        .customerId(
                                savedAccount
                                        .getCustomerId()
                                        .toString()
                        )


                        .amount(
                                request.getAmount()
                        )


                        .currentBalance(
                                savedAccount.getBalance()
                        )


                        .currency(
                                com.logicminers.banking.events.enums.Currency
                                        .valueOf(
                                                savedAccount
                                                        .getCurrency()
                                                        .name()
                                        )
                        )


                        .occurredAt(
                                LocalDateTime.now()
                        )

                        .build();



        accountEventProducer
                .publishMoneyWithdrawn(event);



        return WithdrawResponse.builder()

                .accountNumber(
                        savedAccount.getAccountNumber()
                )

                .withdrawnAmount(
                        request.getAmount()
                )

                .previousBalance(
                        previousBalance
                )

                .currentBalance(
                        savedAccount.getBalance()
                )

                .message(
                        "Amount withdrawn successfully"
                )

                .build();

    }





    private void validateWithdraw(
            Account account,
            WithdrawRequest request
    ) {


        if(request.getAmount().signum() <= 0){

            throw new ApiException(
                    ErrorCode.INVALID_WITHDRAW_AMOUNT
            );

        }


        if(account.getStatus()!=AccountStatus.ACTIVE){

            throw new ApiException(
                    ErrorCode.ACCOUNT_NOT_ACTIVE
            );

        }


        if(account.getBalance()
                .compareTo(request.getAmount()) < 0){

            throw new ApiException(
                    ErrorCode.INSUFFICIENT_BALANCE
            );

        }

    }
    private AccountStatusResponse buildStatusResponse(
            Account account,
            String message
    ) {

        return AccountStatusResponse.builder()

                .accountNumber(
                        account.getAccountNumber()
                )

                .accountStatus(
                        account.getStatus()
                )

                .message(
                        message
                )

                .build();
    }
    @Override
    public AccountResponse getAccountById(UUID id) {

        log.info(
                "Fetching account by id {}",
                id
        );


        Account account =
                accountRepository
                        .findById(id)
                        .orElseThrow(
                                () -> new ApiException(
                                        ErrorCode.ACCOUNT_NOT_FOUND
                                )
                        );


        return mapToAccountResponse(account);

    }
    @Override
    @Transactional
    public TransferResponse transfer(
            TransferRequest request
    ) {


        log.info(
                "Starting transfer from {} to {} amount {}",
                request.getSourceAccountNumber(),
                request.getTargetAccountNumber(),
                request.getAmount()
        );


        Account sourceAccount =
                findAccountByAccountNumber(
                        request.getSourceAccountNumber()
                );


        Account targetAccount =
                findAccountByAccountNumber(
                        request.getTargetAccountNumber()
                );


        validateTransfer(
                sourceAccount,
                targetAccount,
                request
        );


        debitAccount(
                sourceAccount,
                request.getAmount()
        );


        creditAccount(
                targetAccount,
                request.getAmount()
        );


        Account savedSource =
                saveAccount(sourceAccount);


        Account savedTarget =
                saveAccount(targetAccount);



        // ==========================================
// Post Transaction To Ledger Service
// ==========================================

        LedgerPostTransactionRequest ledgerRequest =
                LedgerPostTransactionRequest.builder()

                        .transactionId(
                                UUID.randomUUID().toString()
                        )

                        .transactionType(
                                com.logicminers.banking.events.enums.TransactionType.TRANSFER
                        )

                        .sourceAccountNumber(
                                savedSource.getAccountNumber()
                        )

                        .destinationAccountNumber(
                                savedTarget.getAccountNumber()
                        )

                        .amount(
                                request.getAmount()
                        )

                        .currency(
                                com.logicminers.banking.events.enums.Currency.valueOf(
                                        savedSource.getCurrency().name()
                                )
                        )

                        .description(
                                "Account Transfer"
                        )

                        .build();

        ledgerClient.postTransaction(
                ledgerRequest
        );



        MoneyTransferredEvent event =
                MoneyTransferredEvent.builder()

                        .eventId(
                                UUID.randomUUID()
                        )

                        .eventType(
                                EventType.MONEY_TRANSFERRED
                        )

                        .sourceAccountNumber(
                                savedSource.getAccountNumber()
                        )

                        .targetAccountNumber(
                                savedTarget.getAccountNumber()
                        )

                        .sourceCustomerId(
                                savedSource
                                        .getCustomerId()
                                        .toString()
                        )

                        .targetCustomerId(
                                savedTarget
                                        .getCustomerId()
                                        .toString()
                        )

                        .amount(
                                request.getAmount()
                        )

                        .currency(
                                com.logicminers.banking.events.enums.Currency
                                        .valueOf(
                                                savedSource
                                                        .getCurrency()
                                                        .name()
                                        )
                        )

                        .sourceBalanceAfter(
                                savedSource.getBalance()
                        )

                        .targetBalanceAfter(
                                savedTarget.getBalance()
                        )

                        .occurredAt(
                                LocalDateTime.now()
                        )

                        .build();



        accountEventProducer
                .publishMoneyTransferred(event);



        return TransferResponse.builder()

                .sourceAccountNumber(
                        savedSource.getAccountNumber()
                )

                .targetAccountNumber(
                        savedTarget.getAccountNumber()
                )

                .transferredAmount(
                        request.getAmount()
                )

                .sourceCurrentBalance(
                        savedSource.getBalance()
                )

                .targetCurrentBalance(
                        savedTarget.getBalance()
                )

                .message(
                        "Transfer completed successfully"
                )

                .build();

    }


    private void debitAccount(
            Account account,
            BigDecimal amount
    ) {

        account.setBalance(
                account.getBalance()
                        .subtract(amount)
        );

    }



    private void creditAccount(
            Account account,
            BigDecimal amount
    ) {

        account.setBalance(
                account.getBalance()
                        .add(amount)
        );

    }
    private void validateTransfer(
            Account sourceAccount,
            Account targetAccount,
            TransferRequest request
    ) {


        if(request.getAmount().signum() <= 0){

            throw new ApiException(
                    ErrorCode.INVALID_TRANSFER_AMOUNT
            );

        }


        if(sourceAccount.getAccountNumber()
                .equals(targetAccount.getAccountNumber())){

            throw new ApiException(
                    ErrorCode.SAME_ACCOUNT_TRANSFER
            );

        }


        if(sourceAccount.getStatus()!=AccountStatus.ACTIVE
                ||
                targetAccount.getStatus()!=AccountStatus.ACTIVE){

            throw new ApiException(
                    ErrorCode.ACCOUNT_NOT_ACTIVE
            );

        }


        if(sourceAccount.getBalance()
                .compareTo(request.getAmount()) < 0){

            throw new ApiException(
                    ErrorCode.INSUFFICIENT_BALANCE
            );

        }

    }
    @Override
    public AccountStatusResponse closeAccount(
            String accountNumber
    ) {


        log.info(
                "Starting close account request for {}",
                accountNumber
        );


        Account account =
                findAccountByAccountNumber(
                        accountNumber
                );


        validateCloseAccount(account);



        account.setStatus(
                AccountStatus.CLOSED
        );


        Account savedAccount =
                saveAccount(account);



        AccountClosedEvent event =
                AccountClosedEvent.builder()

                        .eventId(
                                UUID.randomUUID()
                        )

                        .eventType(
                                EventType.ACCOUNT_CLOSED
                        )

                        .accountNumber(
                                savedAccount.getAccountNumber()
                        )

                        .customerId(
                                savedAccount
                                        .getCustomerId()
                                        .toString()
                        )

                        .status(
                                com.logicminers.banking.events.enums.AccountStatus
                                        .valueOf(
                                                savedAccount
                                                        .getStatus()
                                                        .name()
                                        )
                        )

                        .occurredAt(
                                LocalDateTime.now()
                        )

                        .build();



        accountEventProducer
                .publishAccountClosed(event);



        return buildStatusResponse(
                savedAccount,
                "Account closed successfully"
        );

    }
    private void validateCloseAccount(
            Account account
    ) {


        if(account.getStatus() == AccountStatus.CLOSED){

            throw new ApiException(
                    ErrorCode.ACCOUNT_ALREADY_CLOSED
            );

        }


        if(account.getBalance()
                .compareTo(BigDecimal.ZERO) != 0){

            throw new ApiException(
                    ErrorCode.ACCOUNT_BALANCE_NOT_ZERO
            );

        }

    }
    @Override
    public BalanceInquiryResponse getAccountBalance(
            String accountNumber
    ) {


        log.info(
                "Fetching balance for account {}",
                accountNumber
        );


        Account account =
                findAccountByAccountNumber(
                        accountNumber
                );


        return BalanceInquiryResponse.builder()

                .accountNumber(
                        account.getAccountNumber()
                )

                .balance(
                        account.getBalance()
                )

                .currency(
                        account.getCurrency()
                )

                .build();

    }
    @Override
    public Page<AccountResponse> getAllAccounts(Pageable pageable) {
        log.info("Starting the getAllAccounts request processing", pageable);

        Page<Account> accounts =
                accountRepository.findAll(pageable);

        return accounts.map(this::mapToAccountResponse);
    }
    @Override
    public Page<AccountResponse> searchAccounts(
            AccountSearchRequest request,
            Pageable pageable
    ) {

        log.info(
                "Searching accounts using dynamic filters."
        );


        Specification<Account> specification =
                AccountSpecification.search(request);



        Page<Account> accounts =
                accountRepository.findAll(
                        specification,
                        pageable
                );


        return accounts.map(
                this::mapToAccountResponse
        );

    }

}