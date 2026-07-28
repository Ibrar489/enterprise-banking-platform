package com.logicminers.banking.ledger.dto.response;

import com.logicminers.banking.ledger.enums.Currency;
import com.logicminers.banking.ledger.enums.EntryType;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Setter
@Builder
public class LedgerEntryResponse {

    private Long id;

    private String accountNumber;

    private EntryType entryType;

    private BigDecimal amount;

    private BigDecimal balanceAfter;

    private Currency currency;

    private LocalDateTime createdAt;

}