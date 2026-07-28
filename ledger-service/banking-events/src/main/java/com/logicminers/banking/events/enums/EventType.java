package com.logicminers.banking.events.enums;

/**
 * ==========================================================
 * Enterprise Banking Event Types
 * ==========================================================
 *
 * Defines every business event that can be published
 * across the banking platform.
 */
public enum EventType {

    ACCOUNT_CREATED,

    MONEY_DEPOSITED,

    MONEY_WITHDRAWN,

    MONEY_TRANSFERRED,

    ACCOUNT_FROZEN,

    ACCOUNT_UNFROZEN,

    ACCOUNT_BLOCKED,

    ACCOUNT_CLOSED

}