package com.logicminers.banking.account.dto.response;

import com.logicminers.banking.account.enums.AccountStatus;
import com.logicminers.banking.account.enums.AccountType;
import com.logicminers.banking.account.enums.CurrencyCode;
import lombok.Builder;
import lombok.Getter;

import java.math.BigDecimal;
import java.util.UUID;

@Getter
@Builder
public class GetAccountResponse {


    private String accountNumber;

    private String iban;

    private UUID customerId;

    private AccountType accountType;

    private CurrencyCode currency;

    private BigDecimal balance;

    private AccountStatus status;

}