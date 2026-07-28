package com.logicminers.banking.account.dto.response;

import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class CreateAccountResponse {

    private String accountNumber;

    private String iban;

    private String message;

}