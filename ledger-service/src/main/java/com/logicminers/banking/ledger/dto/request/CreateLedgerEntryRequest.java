package com.logicminers.banking.ledger.dto.request;

import com.logicminers.banking.ledger.enums.Currency;
import com.logicminers.banking.ledger.enums.EntryType;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
@Builder
public class CreateLedgerEntryRequest {

    private Long journalId;

    private String accountNumber;

    private EntryType entryType;

    private BigDecimal amount;

    private BigDecimal balanceAfter;

    private Currency currency;

}