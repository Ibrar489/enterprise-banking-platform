package com.logicminers.banking.ledger.dto.response;

import com.logicminers.banking.ledger.enums.TransactionType;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@Builder
public class JournalResponse {

    private Long id;

    private String transactionId;

    private TransactionType transactionType;

    private String status;

    private String description;

    private LocalDateTime createdAt;

}