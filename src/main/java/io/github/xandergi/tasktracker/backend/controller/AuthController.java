package io.github.xandergi.tasktracker.backend.controller;

import io.github.xandergi.tasktracker.backend.dto.request.UserRequestDto;
import org.springframework.http.ResponseEntity;

public interface AuthController {

    ResponseEntity<Void> signUp(UserRequestDto dto);

    ResponseEntity<Void> signUpForm(UserRequestDto dto);

    ResponseEntity<Void> signIn(UserRequestDto dto);

    ResponseEntity<Void> signInForm(UserRequestDto dto);
}