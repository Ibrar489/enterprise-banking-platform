   package com.logicminers.banking.ledger.service;

   import com.logicminers.banking.ledger.dto.request.PostTransactionRequest;
   import com.logicminers.banking.ledger.dto.response.PostTransactionResponse;
   import com.logicminers.banking.ledger.dto.request.ReversalRequest;
   import com.logicminers.banking.ledger.dto.response.ReversalResponse;

   public interface PostingEngine {

      PostTransactionResponse postTransaction(
              PostTransactionRequest request
      );

      /**
       * ==========================================
       * Reverse Existing Transaction
       * ==========================================
       */
      ReversalResponse reverseTransaction(
              ReversalRequest request
      );


   }