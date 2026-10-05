package io.github.xandergi.tasktracker.backend.exception;

import lombok.Getter;

@Getter
public class UserNotFoundException extends RuntimeException {
    private final Long userId;

    public UserNotFoundException(Long userId, String message) {
        super(message);
        this.userId = userId;
    }
}