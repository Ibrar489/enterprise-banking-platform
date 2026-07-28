package com.logicminers.banking.ledger.service.posting;


import com.logicminers.banking.ledger.enums.TransactionType;
import com.logicminers.banking.ledger.exception.UnsupportedTransactionTypeException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;

@Component
@Slf4j
public class PostingStrategyRegistry {

    private final Map<com.logicminers.banking.ledger.enums.TransactionType, PostingStrategy> strategyMap;

    public PostingStrategyRegistry(
            List<PostingStrategy> strategies
    ) {

        this.strategyMap = new EnumMap<>(TransactionType.class);

        for (PostingStrategy strategy : strategies) {

            strategyMap.put(
                    strategy.getTransactionType(),
                    strategy
            );

            log.info(
                    "Registered Posting Strategy : {} -> {}",
                    strategy.getTransactionType(),
                    strategy.getClass().getSimpleName()
            );
        }
    }


    public PostingStrategy getStrategy(
            TransactionType transactionType
    ) {

        PostingStrategy strategy =
                strategyMap.get(transactionType);

        if (strategy == null) {

            throw new UnsupportedTransactionTypeException(
                    transactionType
            );
        }

        return strategy;
    }



}