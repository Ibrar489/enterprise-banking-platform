package com.logicminers.banking.notification.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class SmsService {

    public void sendSms(String message) {

        log.info("========================================");
        log.info("SMS NOTIFICATION");
        log.info("Message : {}", message);
        log.info("========================================");

    }

}