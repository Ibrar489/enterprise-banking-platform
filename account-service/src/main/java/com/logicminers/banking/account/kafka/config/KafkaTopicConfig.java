    package com.logicminers.banking.account.kafka.config;

    import com.logicminers.banking.account.kafka.topic.KafkaTopics;
    import org.apache.kafka.clients.admin.NewTopic;
    import org.springframework.context.annotation.Bean;
    import org.springframework.context.annotation.Configuration;
    import org.springframework.kafka.config.TopicBuilder;

    @Configuration
    public class KafkaTopicConfig {

        @Bean
        public NewTopic accountCreatedTopic() {
            return TopicBuilder
                    .name(KafkaTopics.ACCOUNT_CREATED)
                    .partitions(3)
                    .replicas(1)
                    .build();
        }

        @Bean
        public NewTopic moneyDepositedTopic() {
            return TopicBuilder
                    .name(KafkaTopics.MONEY_DEPOSITED)
                    .partitions(3)
                    .replicas(1)
                    .build();
        }

        @Bean
        public NewTopic moneyWithdrawnTopic() {
            return TopicBuilder
                    .name(KafkaTopics.MONEY_WITHDRAWN)
                    .partitions(3)
                    .replicas(1)
                    .build();
        }

        @Bean
        public NewTopic moneyTransferredTopic() {
            return TopicBuilder
                    .name(KafkaTopics.MONEY_TRANSFERRED)
                    .partitions(3)
                    .replicas(1)
                    .build();
        }

        @Bean
        public NewTopic accountFrozenTopic() {
            return TopicBuilder
                    .name(KafkaTopics.ACCOUNT_FROZEN)
                    .partitions(3)
                    .replicas(1)
                    .build();
        }

        @Bean
        public NewTopic accountUnfrozenTopic() {
            return TopicBuilder
                    .name(KafkaTopics.ACCOUNT_UNFROZEN)
                    .partitions(3)
                    .replicas(1)
                    .build();
        }

        @Bean
        public NewTopic accountBlockedTopic() {
            return TopicBuilder
                    .name(KafkaTopics.ACCOUNT_BLOCKED)
                    .partitions(3)
                    .replicas(1)
                    .build();
        }

        @Bean
        public NewTopic accountClosedTopic() {
            return TopicBuilder
                    .name(KafkaTopics.ACCOUNT_CLOSED)
                    .partitions(3)
                    .replicas(1)
                    .build();
        }
    }