package io.github.xandergi.tasktracker.backend.exception;

import lombok.Getter;

@Getter
public class TaskNotFoundException extends RuntimeException {
    private final Long taskId;
    private final Long ownerId;

    public TaskNotFoundException(Long taskId, Long ownerId, String message) {
        super(message);
        this.taskId = taskId;
        this.ownerId = ownerId;
    }
}