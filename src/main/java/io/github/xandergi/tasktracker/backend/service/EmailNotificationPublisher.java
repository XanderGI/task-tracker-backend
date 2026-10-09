package io.github.xandergi.tasktracker.backend.service;

public interface EmailNotificationPublisher {

    void sendWelcomeMessage(String email);
}