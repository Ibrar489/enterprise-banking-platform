package com.logicminers.banking.account.dto.response;


import com.logicminers.banking.account.enums.CurrencyCode;
import lombok.*;

import java.math.BigDecimal;
import java.util.Queue;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class BalanceInquiryResponse {
    private String accountNumber;

    private BigDecimal balance;

    private CurrencyCode currency;
}
