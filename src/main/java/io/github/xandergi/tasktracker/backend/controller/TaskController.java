package io.github.xandergi.tasktracker.backend.controller;

import io.github.xandergi.tasktracker.backend.dto.TaskCreateDto;
import io.github.xandergi.tasktracker.backend.dto.TaskResponseDto;
import io.github.xandergi.tasktracker.backend.security.SecurityUser;
import org.springframework.http.ResponseEntity;

public interface TaskController {

    ResponseEntity<TaskResponseDto> createTask(SecurityUser principal, TaskCreateDto dto);
}