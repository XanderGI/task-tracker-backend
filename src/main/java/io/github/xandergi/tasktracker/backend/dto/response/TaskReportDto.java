package io.github.xandergi.tasktracker.backend.dto.response;

import java.time.Instant;

public record TaskReportDto(
        String title,
        String text,
        Instant timestamp
) {
}