package com.logicminers.banking.ledger.dto.response;

import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PostTransactionResponse {

    private String transactionId;

    private String message;

    private boolean success;

}