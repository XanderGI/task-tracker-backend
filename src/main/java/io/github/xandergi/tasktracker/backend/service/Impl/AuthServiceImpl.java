package io.github.xandergi.tasktracker.backend.service.Impl;

import io.github.xandergi.tasktracker.backend.dto.UserRequestDto;
import io.github.xandergi.tasktracker.backend.entity.User;
import io.github.xandergi.tasktracker.backend.exception.UserAlreadyExistException;
import io.github.xandergi.tasktracker.backend.repository.UserRepository;
import io.github.xandergi.tasktracker.backend.service.AuthService;
import io.github.xandergi.tasktracker.backend.service.JwtService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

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

        return jwtService.createToken(normalizeEmail);
    }
}