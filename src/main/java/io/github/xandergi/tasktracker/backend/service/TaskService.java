package io.github.xandergi.tasktracker.backend.service;

import io.github.xandergi.tasktracker.backend.dto.TaskCreateDto;
import io.github.xandergi.tasktracker.backend.dto.TaskEditDto;
import io.github.xandergi.tasktracker.backend.dto.TaskResponseDto;
import io.github.xandergi.tasktracker.backend.dto.TaskUpdateStatusDto;

import java.util.List;

public interface TaskService {

    TaskResponseDto createTask(Long ownerId, TaskCreateDto dto);

    List<TaskResponseDto> getTaskList(Long ownerId);

    TaskResponseDto editTask(Long taskId, Long ownerId, TaskEditDto dto);

    TaskResponseDto updateStatusTask(Long taskId, Long ownerId, TaskUpdateStatusDto dto);

    void deleteTask(Long taskId, Long ownerId);
}