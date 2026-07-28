package com.logicminers.banking.notification.service;

import com.logicminers.banking.events.account.*;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import com.logicminers.banking.ledger.LedgerTransactionPostedEvent;

@Service
@RequiredArgsConstructor
@Slf4j
public class NotificationDispatcher {

    private final EmailService emailService;

    private final SmsService smsService;

    private final PushNotificationService pushNotificationService;

    /* *
     * ==========================================================
     * ACCOUNT CREATED
     * ==========================================================
     */
    public void handleAccountCreated(AccountCreatedEvent event) {

        log.info("========================================");
        log.info("Dispatching Account Created Notifications");
        log.info("Account Number : {}", event.getAccountNumber());
        log.info("Customer Id : {}", event.getCustomerId());
        log.info("========================================");

        String subject = "Account Created Successfully";

        String message =
                "Your account "
                        + event.getAccountNumber()
                        + " has been created successfully.";

        emailService.sendEmail(subject, message);

        smsService.sendSms(message);

        pushNotificationService.sendPushNotification(message);
    }


    public void handleMoneyDeposited(MoneyDepositedEvent event) {

        log.info("========================================");
        log.info("Dispatching Money Deposited Notifications");
        log.info("Account Number : {}", event.getAccountNumber());
        log.info("Customer Id    : {}", event.getCustomerId());
        log.info("Amount         : {}", event.getAmount());
        log.info("========================================");

        String subject = "Money Deposited Successfully";

        String message =
                "An amount of "
                        + event.getAmount()
                        + " "
                        + event.getCurrency()
                        + " has been deposited into your account "
                        + event.getAccountNumber()
                        + ". Current Balance: "
                        + event.getCurrentBalance()
                        + ".";

        emailService.sendEmail(subject, message);

        smsService.sendSms(message);

        pushNotificationService.sendPushNotification(message);
    }

    /**
     * ==========================================================
     * MONEY WITHDRAWN
     * ==========================================================
     */
    public void handleMoneyWithdrawn(MoneyWithdrawnEvent event) {

        log.info("========================================");
        log.info("Dispatching Money Withdrawn Notifications");
        log.info("Account Number : {}", event.getAccountNumber());
        log.info("Customer Id    : {}", event.getCustomerId());
        log.info("Amount         : {}", event.getAmount());
        log.info("========================================");

        String subject = "Money Withdrawn Successfully";

        String message =
                "An amount of "
                        + event.getAmount()
                        + " "
                        + event.getCurrency()
                        + " has been withdrawn from your account "
                        + event.getAccountNumber()
                        + ". Current Balance: "
                        + event.getCurrentBalance()
                        + ".";

        emailService.sendEmail(subject, message);

        smsService.sendSms(message);

        pushNotificationService.sendPushNotification(message);
    }

    public void handleMoneyTransferred(MoneyTransferredEvent event) {

        log.info("========================================");
        log.info("Dispatching Money Transfer Notification");
        log.info("========================================");

        String subject = "Money Transfer";

        String message =
                "SAR "
                        + event.getAmount()
                        + " transferred from "
                        + event.getSourceAccountNumber()
                        + " to "
                        + event.getTargetAccountNumber()
                        + ".";

        emailService.sendEmail(subject, message);
        smsService.sendSms(message);
        pushNotificationService.sendPushNotification(message);
    }

    public void handleAccountFrozen(AccountFrozenEvent event) {

        log.info("Dispatching Account Frozen Notification");

        String subject = "Account Frozen";

        String message =
                "Your account "
                        + event.getAccountNumber()
                        + " has been frozen.";

        emailService.sendEmail(subject, message);
        smsService.sendSms(message);
        pushNotificationService.sendPushNotification(message);
    }

    public void handleAccountUnfrozen(AccountUnfrozenEvent event) {

        log.info("Dispatching Account Unfrozen Notification");

        String subject = "Account Unfrozen";

        String message =
                "Your account "
                        + event.getAccountNumber()
                        + " has been unfrozen.";

        emailService.sendEmail(subject, message);
        smsService.sendSms(message);
        pushNotificationService.sendPushNotification(message);
    }

    public void handleAccountBlocked(AccountBlockedEvent event) {

        log.info("Dispatching Account Blocked Notification");

        String subject = "Account Blocked";

        String message =
                "Your account "
                        + event.getAccountNumber()
                        + " has been blocked.";

        emailService.sendEmail(subject, message);
        smsService.sendSms(message);
        pushNotificationService.sendPushNotification(message);
    }
    public void handleAccountClosed(AccountClosedEvent event) {

        log.info("Dispatching Account Closed Notification");

        String subject = "Account Closed";

        String message =
                "Your account "
                        + event.getAccountNumber()
                        + " has been closed.";

        emailService.sendEmail(subject, message);
        smsService.sendSms(message);
        pushNotificationService.sendPushNotification(message);
    }

    /**
     * ==========================================================
     * LEDGER TRANSACTION POSTED
     * ==========================================================
     */
    public void handleLedgerTransactionPosted(
            LedgerTransactionPostedEvent event
    ) {

        log.info("========================================");
        log.info("Dispatching Ledger Transaction Notification");
        log.info("Transaction Id : {}", event.getTransactionId());
        log.info("Journal Id     : {}", event.getJournalId());
        log.info("Amount         : {}", event.getAmount());
        log.info("========================================");

        String subject = "Transaction Posted Successfully";

        String message =
                "Your "
                        + event.getTransactionType()
                        + " transaction of "
                        + event.getAmount()
                        + " "
                        + event.getCurrency()
                        + " has been posted successfully.";

        emailService.sendEmail(subject, message);

        smsService.sendSms(message);

        pushNotificationService.sendPushNotification(message);
    }

}