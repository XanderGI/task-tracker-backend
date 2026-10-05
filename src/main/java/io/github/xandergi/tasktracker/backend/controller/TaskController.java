package io.github.xandergi.tasktracker.backend.controller;

import io.github.xandergi.tasktracker.backend.dto.TaskCreateDto;
import io.github.xandergi.tasktracker.backend.dto.TaskEditDto;
import io.github.xandergi.tasktracker.backend.dto.TaskResponseDto;
import io.github.xandergi.tasktracker.backend.dto.TaskUpdateStatusDto;
import io.github.xandergi.tasktracker.backend.security.SecurityUser;
import org.springframework.http.ResponseEntity;

import java.util.List;

public interface TaskController {

    ResponseEntity<TaskResponseDto> createTask(SecurityUser principal, TaskCreateDto dto);

    ResponseEntity<List<TaskResponseDto>> getTaskList(SecurityUser principal);

    ResponseEntity<TaskResponseDto> editTask(Long id, SecurityUser principal, TaskEditDto dto);

    ResponseEntity<TaskResponseDto> updateStatusTask(Long id, SecurityUser principal, TaskUpdateStatusDto dto);

    ResponseEntity<Void> deleteTask(Long id, SecurityUser principal);
}