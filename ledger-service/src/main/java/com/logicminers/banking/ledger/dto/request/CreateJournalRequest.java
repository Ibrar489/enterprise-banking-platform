package com.logicminers.banking.ledger.dto.request;

import com.logicminers.banking.ledger.enums.TransactionType;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Builder
public class CreateJournalRequest {

    private TransactionType transactionType;

    private String description;

    private String status;

}