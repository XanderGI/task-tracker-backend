package io.github.xandergi.tasktracker.backend.service;

import io.github.xandergi.tasktracker.backend.dto.response.UserResponseDto;
import io.github.xandergi.tasktracker.backend.security.SecurityUser;

public interface UserService {

    UserResponseDto getCurrentUser(SecurityUser user);
}