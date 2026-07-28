package com.logicminers.banking.ledger.dto.request;

import com.logicminers.banking.ledger.enums.Currency;
import com.logicminers.banking.ledger.enums.TransactionType;
import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PostTransactionRequest {

    private String transactionId;

    private TransactionType transactionType;

    private String sourceAccountNumber;

    private String destinationAccountNumber;

    private BigDecimal amount;

    private Currency currency;

    private String description;

}