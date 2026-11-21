package io.github.xandergi.tasktracker.backend.dto.response;

import java.time.Instant;

public record TaskResponseDto(
        long id,
        String title,
        String text,
        boolean isFinished,
        Instant finishedAt
) {
}