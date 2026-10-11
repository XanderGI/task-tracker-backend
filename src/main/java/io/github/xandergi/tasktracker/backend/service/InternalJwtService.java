package io.github.xandergi.tasktracker.backend.service;

public interface InternalJwtService {

    String parseToken(String token);
}