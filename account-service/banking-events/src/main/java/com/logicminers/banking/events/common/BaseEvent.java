package com.logicminers.banking.events.common;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import com.logicminers.banking.events.account.AccountBlockedEvent;
import com.logicminers.banking.events.account.AccountClosedEvent;
import com.logicminers.banking.events.account.AccountCreatedEvent;
import com.logicminers.banking.events.account.AccountFrozenEvent;
import com.logicminers.banking.events.account.AccountUnfrozenEvent;
import com.logicminers.banking.events.account.MoneyDepositedEvent;
import com.logicminers.banking.events.account.MoneyTransferredEvent;
import com.logicminers.banking.events.account.MoneyWithdrawnEvent;
import com.logicminers.banking.events.enums.EventType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.UUID;

/**
 * ==========================================================
 * Base Integration Event
 * ==========================================================
 *
 * Parent class for every event published across
 * the Enterprise Banking Platform.
 */
@Data
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
@JsonTypeInfo(
        use = JsonTypeInfo.Id.NAME,
        include = JsonTypeInfo.As.PROPERTY,
        property = "eventClass"
)
@JsonSubTypes({
        @JsonSubTypes.Type(value = AccountCreatedEvent.class, name = "AccountCreatedEvent"),
        @JsonSubTypes.Type(value = MoneyDepositedEvent.class, name = "MoneyDepositedEvent"),
        @JsonSubTypes.Type(value = MoneyWithdrawnEvent.class, name = "MoneyWithdrawnEvent"),
        @JsonSubTypes.Type(value = MoneyTransferredEvent.class, name = "MoneyTransferredEvent"),
        @JsonSubTypes.Type(value = AccountFrozenEvent.class, name = "AccountFrozenEvent"),
        @JsonSubTypes.Type(value = AccountUnfrozenEvent.class, name = "AccountUnfrozenEvent"),
        @JsonSubTypes.Type(value = AccountBlockedEvent.class, name = "AccountBlockedEvent"),
        @JsonSubTypes.Type(value = AccountClosedEvent.class, name = "AccountClosedEvent")
})
public abstract class BaseEvent implements Serializable {

    /**
     * Unique Event Identifier
     */
    private UUID eventId;

    /**
     * Business Event Type
     */
    private EventType eventType;

    /**
     * Time when the business event occurred
     */
    private LocalDateTime occurredAt;

}