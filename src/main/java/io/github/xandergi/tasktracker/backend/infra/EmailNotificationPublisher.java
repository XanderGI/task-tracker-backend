package io.github.xandergi.tasktracker.backend.infra;

public interface EmailNotificationPublisher {

    void sendWelcomeMessage(String email);
}