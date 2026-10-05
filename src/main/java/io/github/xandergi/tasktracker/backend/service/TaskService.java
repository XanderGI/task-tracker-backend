package io.github.xandergi.tasktracker.backend.service;

import io.github.xandergi.tasktracker.backend.dto.TaskCreateDto;
import io.github.xandergi.tasktracker.backend.dto.TaskResponseDto;

public interface TaskService {

    TaskResponseDto createTask(Long ownerId, TaskCreateDto dto);
}