package com.logicminers.banking.account.dto.request;

import com.logicminers.banking.account.enums.AccountType;
import com.logicminers.banking.account.enums.CurrencyCode;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UpdateAccountRequest {

    /**
     * New Account Type
     * Example:
     * SAVINGS -> CURRENT
     */
    @NotNull(message = "Account type is required")
    private AccountType accountType;

    /**
     * Currency of the account
     * Example:
     * SAR
     * USD
     * EUR
     */
    @NotNull(message = "Currency is required")
    private CurrencyCode currency;

}