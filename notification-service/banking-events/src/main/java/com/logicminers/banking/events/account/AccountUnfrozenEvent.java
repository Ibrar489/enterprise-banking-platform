package com.logicminers.banking.events.account;

import com.logicminers.banking.events.common.BaseEvent;
import com.logicminers.banking.events.enums.AccountStatus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

/**
 * Published when an account is unfrozen.
 */
@Data
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class AccountUnfrozenEvent extends BaseEvent {

    private String customerId;

    private String accountNumber;

    private AccountStatus status;

}