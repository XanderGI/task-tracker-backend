package io.github.xandergi.tasktracker.backend.service;

import io.github.xandergi.tasktracker.backend.dto.UserRequestDto;

public interface AuthService {

    String signUp(UserRequestDto dto);

    String signIn(UserRequestDto dto);
}