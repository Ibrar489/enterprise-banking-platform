package com.logicminers.banking.account.service;

import com.logicminers.banking.account.dto.request.*;
import com.logicminers.banking.account.dto.response.*;
import com.logicminers.banking.account.entity.Account;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.UUID;

public interface AccountService {

    CreateAccountResponse createAccount(CreateAccountRequest request);

    GetAccountResponse getAccountByAccountNumber(String accountNumber);

    List<AccountResponse> findByCustomerId(UUID customerId);

    AccountResponse getAccountById(UUID id);

    UpdateAccountResponse updateAccount(
            String accountNumber,
            UpdateAccountRequest request
    );
    AccountStatusResponse freezeAccount(String accountNumber);
    AccountStatusResponse unfreezeAccount(String accountNumber);
    AccountStatusResponse blockAccount(String accountNumber);
    public DepositResponse deposit(
            String accountNumber,
            DepositRequest request
    );
    WithdrawResponse withdraw(
            String accountNumber,
            WithdrawRequest request
    );

    TransferResponse transfer(TransferRequest request);

    AccountStatusResponse closeAccount(String accountNumber);

    BalanceInquiryResponse getAccountBalance(String accountNumber);

    Page<AccountResponse> getAllAccounts(Pageable pageable);

    Page<AccountResponse> searchAccounts(
            AccountSearchRequest request,
            Pageable pageable);


}