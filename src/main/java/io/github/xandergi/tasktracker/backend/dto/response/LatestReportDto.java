package io.github.xandergi.tasktracker.backend.dto.response;

import java.time.Instant;

public record LatestReportDto(
        Instant generatedAt,
        String text
) {
}