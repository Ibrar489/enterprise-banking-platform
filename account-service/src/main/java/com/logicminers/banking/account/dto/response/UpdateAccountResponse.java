package com.logicminers.banking.account.dto.response;

import com.logicminers.banking.account.enums.AccountStatus;
import com.logicminers.banking.account.enums.AccountType;
import com.logicminers.banking.account.enums.CurrencyCode;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UpdateAccountResponse {

    /**
     * Bank Account Number
     */
    private String accountNumber;

    /**
     * International Bank Account Number
     */
    private String iban;

    /**
     * Current Account Type
     */
    private AccountType accountType;

    /**
     * Current Currency
     */
    private CurrencyCode currency;

    /**
     * Current Account Status
     */
    private AccountStatus status;

    /**
     * Success Message
     */
    private String message;

}