package com.logicminers.banking.notification.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class EmailService {

    public void sendEmail(
            String subject,
            String message
    ) {

        log.info("========================================");
        log.info("EMAIL NOTIFICATION");
        log.info("Subject : {}", subject);
        log.info("Message : {}", message);
        log.info("========================================");

    }

}