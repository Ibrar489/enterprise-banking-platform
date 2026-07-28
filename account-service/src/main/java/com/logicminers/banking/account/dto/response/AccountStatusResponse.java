package com.logicminers.banking.account.dto.response;

import com.logicminers.banking.account.enums.AccountStatus;
import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AccountStatusResponse {

    private String accountNumber;

    private AccountStatus accountStatus;

    private String message;
}
