package com.logicminers.banking.account.dto.response;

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
public class DepositResponse {

    private String accountNumber;

    private BigDecimal previousBalance;

    private BigDecimal depositedAmount;

    private BigDecimal currentBalance;

    private String message;

}