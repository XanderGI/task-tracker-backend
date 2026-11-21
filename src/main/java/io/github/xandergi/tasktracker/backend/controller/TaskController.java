package io.github.xandergi.tasktracker.backend.controller;

import io.github.xandergi.tasktracker.backend.dto.request.TaskCreateDto;
import io.github.xandergi.tasktracker.backend.dto.request.TaskEditDto;
import io.github.xandergi.tasktracker.backend.dto.response.TaskResponseDto;
import io.github.xandergi.tasktracker.backend.dto.request.TaskUpdateStatusDto;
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