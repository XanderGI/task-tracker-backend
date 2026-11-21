package io.github.xandergi.tasktracker.backend.controller.impl;

import io.github.xandergi.tasktracker.backend.controller.AuthController;
import io.github.xandergi.tasktracker.backend.dto.request.UserRequestDto;
import io.github.xandergi.tasktracker.backend.service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class AuthControllerImpl implements AuthController {
    private final AuthService authService;

    @Override
    @PostMapping(value = "/user", consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Void> signUp(@Valid @RequestBody UserRequestDto dto) {
        String accessToken = authService.signUp(dto);

        return buildSuccessResponse(accessToken);
    }

    @Override
    @PostMapping(value = "/user", consumes = MediaType.APPLICATION_FORM_URLENCODED_VALUE)
    public ResponseEntity<Void> signUpForm(@Valid UserRequestDto dto) {
        String accessToken = authService.signUp(dto);

        return buildSuccessResponse(accessToken);
    }

    @Override
    @PostMapping(value = "/auth/login", consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Void> signIn(@Valid @RequestBody UserRequestDto dto) {
        String accessToken = authService.signIn(dto);

        return buildSuccessResponse(accessToken);
    }

    @Override
    @PostMapping(value = "/auth/login", consumes = MediaType.APPLICATION_FORM_URLENCODED_VALUE)
    public ResponseEntity<Void> signInForm(@Valid UserRequestDto dto) {
        String accessToken = authService.signIn(dto);

        return buildSuccessResponse(accessToken);
    }

    private ResponseEntity<Void> buildSuccessResponse(String jwtToken) {
        return ResponseEntity.ok()
                .header(HttpHeaders.AUTHORIZATION, "Bearer ".concat(jwtToken))
                .build();
    }
}