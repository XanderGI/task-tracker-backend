package io.github.xandergi.tasktracker.backend.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record UserRequestDto(
        @NotBlank(message = "Email cannot be empty")
        @Email(message = "Email must be correct format")
        @Size(max = 255)
        String email,

        @NotBlank(message = "Password cannot be empty")
        @Size(min = 8, max = 64, message = "Password must be between {min} and {max} characters long")
        String password
) {
}