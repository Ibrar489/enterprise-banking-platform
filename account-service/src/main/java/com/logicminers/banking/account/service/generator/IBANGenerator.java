package com.logicminers.banking.account.service.generator;

import org.springframework.stereotype.Service;

@Service
public class IBANGenerator {

    private static final String COUNTRY_CODE = "SA";

    private static final String CHECK_DIGITS = "03";

    private static final String BANK_CODE = "8000";

    public String generateIBAN(String accountNumber) {

        return COUNTRY_CODE
                + CHECK_DIGITS
                + BANK_CODE
                + accountNumber;
    }
}