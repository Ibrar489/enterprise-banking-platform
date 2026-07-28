package com.logicminers.banking.account.dto.response;

import com.logicminers.banking.account.enums.AccountStatus;
import com.logicminers.banking.account.enums.AccountType;
import com.logicminers.banking.account.enums.CurrencyCode;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AccountResponse {

    private String accountNumber;

    private String iban;

    private AccountType accountType;

    private CurrencyCode currency;

    private BigDecimal balance;

    private AccountStatus status;

}