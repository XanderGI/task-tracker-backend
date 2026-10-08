package io.github.xandergi.tasktracker.backend.event;

public record WelcomeMessageEvent(
        String recipient,
        String title,
        String text
) {
}