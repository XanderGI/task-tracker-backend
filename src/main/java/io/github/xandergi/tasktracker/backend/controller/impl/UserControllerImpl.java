package io.github.xandergi.tasktracker.backend.controller.impl;

import io.github.xandergi.tasktracker.backend.controller.UserController;
import io.github.xandergi.tasktracker.backend.dto.response.UserResponseDto;
import io.github.xandergi.tasktracker.backend.security.SecurityUser;
import io.github.xandergi.tasktracker.backend.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class UserControllerImpl implements UserController {
    private final UserService userService;

    @Override
    @GetMapping("/user")
    public ResponseEntity<UserResponseDto> getCurrentUser(@AuthenticationPrincipal SecurityUser principal) {
        return ResponseEntity.ok(userService.getCurrentUser(principal));
    }
}