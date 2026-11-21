package io.github.xandergi.tasktracker.backend.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.Instant;
import java.util.UUID;

public record LatestReportWriteDto(
        @Email
        @NotBlank(message = "email must not be blank")
        String email,

        @NotNull
        UUID requestId,

        @NotNull
        Instant requestedAt,

        @NotNull
        Instant generatedAt,

        @NotBlank(message = "text must not be blank")
        String text
) {
}