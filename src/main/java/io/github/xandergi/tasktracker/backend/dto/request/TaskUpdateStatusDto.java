package io.github.xandergi.tasktracker.backend.dto.request;

import jakarta.validation.constraints.NotNull;

public record TaskUpdateStatusDto(
        @NotNull(message = "Field can only take the values true or false.")
        Boolean done
) {
}