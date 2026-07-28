package com.logicminers.banking.account.client.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;

@Configuration
public class LedgerClientConfig {

    @Bean
    public RestClient ledgerRestClient(
            @Value("${ledger.base-url}") String ledgerBaseUrl
    ) {

        return RestClient.builder()
                .baseUrl(ledgerBaseUrl)
                .build();

    }

}