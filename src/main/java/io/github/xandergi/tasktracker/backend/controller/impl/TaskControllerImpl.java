package io.github.xandergi.tasktracker.backend.controller.impl;

import io.github.xandergi.tasktracker.backend.controller.TaskController;
import io.github.xandergi.tasktracker.backend.dto.request.TaskCreateDto;
import io.github.xandergi.tasktracker.backend.dto.request.TaskEditDto;
import io.github.xandergi.tasktracker.backend.dto.response.TaskResponseDto;
import io.github.xandergi.tasktracker.backend.dto.request.TaskUpdateStatusDto;
import io.github.xandergi.tasktracker.backend.security.SecurityUser;
import io.github.xandergi.tasktracker.backend.service.TaskService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class TaskControllerImpl implements TaskController {
    private final TaskService taskService;

    @Override
    @PostMapping("/tasks")
    public ResponseEntity<TaskResponseDto> createTask(
            @AuthenticationPrincipal SecurityUser principal,
            @Valid @RequestBody TaskCreateDto dto) {
        TaskResponseDto response = taskService.createTask(principal.getId(), dto);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }

    @Override
    @GetMapping("/tasks")
    public ResponseEntity<List<TaskResponseDto>> getTaskList(
            @AuthenticationPrincipal SecurityUser principal) {
        List<TaskResponseDto> tasksDto = taskService.getTaskList(principal.getId());

        return ResponseEntity.ok(tasksDto);
    }

    @Override
    @PutMapping("/tasks/{id}")
    public ResponseEntity<TaskResponseDto> editTask(
            @PathVariable Long id,
            @AuthenticationPrincipal SecurityUser principal,
            @Valid @RequestBody TaskEditDto dto) {
        TaskResponseDto response = taskService.editTask(id, principal.getId(), dto);

        return ResponseEntity.ok(response);
    }

    @Override
    @PatchMapping("/tasks/{id}/status")
    public ResponseEntity<TaskResponseDto> updateStatusTask(
            @PathVariable Long id,
            @AuthenticationPrincipal SecurityUser principal,
            @Valid @RequestBody TaskUpdateStatusDto dto) {
        TaskResponseDto response = taskService.updateStatusTask(id, principal.getId(), dto);

        return ResponseEntity.ok(response);
    }

    @Override
    @DeleteMapping("/tasks/{id}")
    public ResponseEntity<Void> deleteTask(
            @PathVariable Long id,
            @AuthenticationPrincipal SecurityUser principal) {
        taskService.deleteTask(id, principal.getId());

        return ResponseEntity
                .noContent()
                .build();
    }
}