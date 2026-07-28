package com.logicminers.banking.ledger.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ReversalResponse {

    /**
     * ==========================================
     * Reversal Information
     * ==========================================
     */
    private String originalTransactionId;

    private String reversalTransactionId;

    private boolean success;

    private String message;

}