package io.github.xandergi.tasktracker.backend.controller;

import io.github.xandergi.tasktracker.backend.dto.response.UserResponseDto;
import io.github.xandergi.tasktracker.backend.security.SecurityUser;
import org.springframework.http.ResponseEntity;

public interface UserController {

    public ResponseEntity<UserResponseDto> getCurrentUser(SecurityUser principal);
}