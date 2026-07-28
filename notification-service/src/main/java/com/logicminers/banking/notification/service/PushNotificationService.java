package com.logicminers.banking.notification.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class PushNotificationService {

    public void sendPushNotification(String message) {

        log.info("========================================");
        log.info("PUSH NOTIFICATION");
        log.info("Message : {}", message);
        log.info("========================================");

    }

}