package com.logicminers.banking.account.dto.request;

import com.logicminers.banking.account.enums.AccountStatus;
import com.logicminers.banking.account.enums.AccountType;
import com.logicminers.banking.account.enums.CurrencyCode;
import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AccountSearchRequest {

    private AccountStatus status;

    private AccountType accountType;

    private CurrencyCode currency;

}