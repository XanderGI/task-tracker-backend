package io.github.xandergi.tasktracker.backend.service;

public interface JwtService {

    String createToken(String email);

    String parseToken(String secret);
}