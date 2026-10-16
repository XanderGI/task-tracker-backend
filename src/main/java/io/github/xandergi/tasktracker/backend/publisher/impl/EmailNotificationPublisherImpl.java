package io.github.xandergi.tasktracker.backend.publisher.impl;

import io.github.xandergi.tasktracker.backend.event.WelcomeMessageEvent;
import io.github.xandergi.tasktracker.backend.service.EmailNotificationPublisher;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RequiredArgsConstructor
public class EmailNotificationPublisherImpl implements EmailNotificationPublisher {
    public static final String WELCOME_TITLE = "Welcome to Task Tracker!";
    public static final String WELCOME_TEXT = """
            Hello! Your registration on Task Tracker was successful.
            """.stripTrailing();

    @Value("${app.kafka.topics.email-sending-tasks}")
    private String emailSenderTopic;

    private final KafkaTemplate<String, WelcomeMessageEvent> kafkaTemplate;

    @Override
    public void sendWelcomeMessage(String email) {
        WelcomeMessageEvent event = new WelcomeMessageEvent(email, WELCOME_TITLE, WELCOME_TEXT);

        kafkaTemplate.send(emailSenderTopic, email, event)
                .whenComplete((result, exception) -> {
                    if (exception != null) {
                        log.error("Failed to send message! {}", exception.getMessage());
                    } else {
                        log.info("Sent message: partition={}, offset={}",
                                result.getRecordMetadata().partition(),
                                result.getRecordMetadata().offset());
                    }
                });
    }
}