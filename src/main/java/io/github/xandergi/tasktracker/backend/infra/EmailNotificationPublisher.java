package io.github.xandergi.tasktracker.backend.infra;

public interface EmailNotificationPublisher {

    void sentWelcomeMessage(String email);
}