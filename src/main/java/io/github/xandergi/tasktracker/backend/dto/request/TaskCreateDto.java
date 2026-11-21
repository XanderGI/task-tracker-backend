package io.github.xandergi.tasktracker.backend.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record TaskCreateDto(

        @NotBlank(message = "title must not be blank")
        @Size(max = 256, message = "Title must not exceed {max} characters")
        String title,

        @Size(max = 512, message = "text must not exceed {max} characters")
        String text
) {
}