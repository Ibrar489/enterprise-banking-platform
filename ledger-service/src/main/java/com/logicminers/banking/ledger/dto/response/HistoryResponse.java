package com.logicminers.banking.ledger.dto.response;

import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class HistoryResponse {

    private String transactionId;

    private String accountNumber;

    private String transactionType;

    private String entryType;

    private BigDecimal amount;

    private String currency;

    private BigDecimal balanceAfter;

    private LocalDateTime createdAt;

}