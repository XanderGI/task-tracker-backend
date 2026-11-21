package io.github.xandergi.tasktracker.backend.exception;

public class ReportOwnerNotFoundException extends RuntimeException {
    public ReportOwnerNotFoundException(String message) {
        super(message);
    }
}