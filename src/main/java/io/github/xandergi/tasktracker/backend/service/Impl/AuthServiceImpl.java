package io.github.xandergi.tasktracker.backend.service.Impl;

import io.github.xandergi.tasktracker.backend.dto.request.UserRequestDto;
import io.github.xandergi.tasktracker.backend.entity.User;
import io.github.xandergi.tasktracker.backend.exception.UserAlreadyExistException;
import io.github.xandergi.tasktracker.backend.service.EmailNotificationPublisher;
import io.github.xandergi.tasktracker.backend.repository.UserRepository;
import io.github.xandergi.tasktracker.backend.service.AuthService;
import io.github.xandergi.tasktracker.backend.service.JwtService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;
    private final EmailNotificationPublisher publisher;

    @Override
    public String signUp(UserRequestDto dto) {
        String normalizeEmail = dto.email().toLowerCase().trim();

        userRepository.findUserByEmail(normalizeEmail)
                .ifPresent(user -> {
                    throw new UserAlreadyExistException("User with this email already exist, please, change email");
                });

        String passwordHash = passwordEncoder.encode(dto.password());

        userRepository.save(new User(normalizeEmail, passwordHash));

        log.info("New user registered: {}", normalizeEmail);

        publisher.sendWelcomeMessage(normalizeEmail);

        return jwtService.createToken(normalizeEmail);
    }

    @Override
    public String signIn(UserRequestDto dto) {
        String normalizeEmail = dto.email().toLowerCase().trim();

        UsernamePasswordAuthenticationToken authToken = new UsernamePasswordAuthenticationToken(normalizeEmail, dto.password());

        authenticationManager.authenticate(authToken);

        return jwtService.createToken(normalizeEmail);
    }
}