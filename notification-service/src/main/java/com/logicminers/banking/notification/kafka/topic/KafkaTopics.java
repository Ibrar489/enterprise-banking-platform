    package com.logicminers.banking.notification.kafka.topic;


    public final class KafkaTopics {

        private KafkaTopics() {
        }

        public static final String ACCOUNT_CREATED = "account-created";

        public static final String MONEY_DEPOSITED = "money-deposited";

        public static final String MONEY_WITHDRAWN = "money-withdrawn";

        public static final String MONEY_TRANSFERRED = "money-transferred";

        public static final String ACCOUNT_FROZEN = "account-frozen";

        public static final String ACCOUNT_UNFROZEN = "account-unfrozen";

        public static final String ACCOUNT_BLOCKED = "account-blocked";

        public static final String ACCOUNT_CLOSED = "account-closed";

        // ============================
        // Ledger Events
        // ============================

        public static final String LEDGER_EVENTS = "ledger_events";


    }