package com.logicminers.banking.account.service.ledger;

import com.logicminers.banking.account.entity.Account;
import com.logicminers.banking.account.repository.AccountRepository;
import com.logicminers.banking.events.account.MoneyDepositedEvent;
import com.logicminers.banking.events.enums.TransactionType;
import com.logicminers.banking.ledger.LedgerTransactionPostedEvent;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class LedgerPostingHandlerImpl
        implements LedgerPostingHandler {

    private final AccountRepository accountRepository;

    @Override
    public void handle(
            LedgerTransactionPostedEvent event
    ) {

        log.info(
                "Processing Ledger Transaction {}",
                event.getTransactionId()
        );

        if (event.getTransactionType() == TransactionType.DEPOSIT) {
            processDeposit(event);
        }

    }

    // <------------ HERE

    private void processDeposit(
            LedgerTransactionPostedEvent event
    ) {

        Account account =
                accountRepository
                        .findByAccountNumber(
                                event.getDestinationAccountNumber()
                        )
                        .orElseThrow(
                                () -> new IllegalStateException(
                                        "Account not found : "
                                                + event.getDestinationAccountNumber()
                                )
                        );

        account.setBalance(
                account.getBalance()
                        .add(event.getAmount())
        );

        accountRepository.save(account);

        log.info(
                "Deposit applied successfully. Account {}, New Balance {}",
                account.getAccountNumber(),
                account.getBalance()
        );

    }

}