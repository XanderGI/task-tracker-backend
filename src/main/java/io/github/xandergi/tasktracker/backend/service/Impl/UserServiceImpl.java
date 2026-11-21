package io.github.xandergi.tasktracker.backend.service.Impl;

import io.github.xandergi.tasktracker.backend.dto.response.UserResponseDto;
import io.github.xandergi.tasktracker.backend.security.SecurityUser;
import io.github.xandergi.tasktracker.backend.service.UserService;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService {

    @Override
    public UserResponseDto getCurrentUser(SecurityUser principal) {
        return new UserResponseDto(principal.getId(), principal.getEmail());
    }
}