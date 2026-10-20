package io.github.xandergi.tasktracker.backend.config;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.TopicBuilder;


@Configuration
public class KafkaConfiguration {

    @Bean
    NewTopic emailSendingTasksTopic(
            @Value("${app.kafka.topics.email-sending-tasks}") String topicName
    ) {
        return TopicBuilder.name(topicName)
                .partitions(2)
                .replicas(1)
                .build();
    }

    @Bean
    NewTopic summarizationRequestTopic(
            @Value("${app.kafka.topics.summarization-requests}") String topicName
    ) {
        return TopicBuilder.name(topicName)
                .partitions(1)
                .replicas(1)
                .build();
    }

    @Bean
    NewTopic summarizationResponseTopic(
            @Value("${app.kafka.topics.summarization-responses}") String topicName
    ) {
        return TopicBuilder.name(topicName)
                .partitions(1)
                .replicas(1)
                .build();
    }
}