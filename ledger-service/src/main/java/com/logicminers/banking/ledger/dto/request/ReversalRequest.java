package com.logicminers.banking.ledger.dto.request;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ReversalRequest {

    /**
     * ==========================================
     * Original Transaction
     * ==========================================
     */
    private String transactionId;

    /**
     * ==========================================
     * Reason
     * ==========================================
     */
    private String reason;

}