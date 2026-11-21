package io.github.xandergi.tasktracker.backend.service;

import io.github.xandergi.tasktracker.backend.dto.request.TaskCreateDto;
import io.github.xandergi.tasktracker.backend.dto.request.TaskEditDto;
import io.github.xandergi.tasktracker.backend.dto.request.TaskUpdateStatusDto;
import io.github.xandergi.tasktracker.backend.dto.response.TaskResponseDto;
import io.github.xandergi.tasktracker.backend.dto.response.UserTasksReportDto;

import java.time.Instant;
import java.util.List;

public interface TaskService {

    TaskResponseDto createTask(Long ownerId, TaskCreateDto dto);

    List<TaskResponseDto> getTaskList(Long ownerId);

    TaskResponseDto editTask(Long taskId, Long ownerId, TaskEditDto dto);

    TaskResponseDto updateStatusTask(Long taskId, Long ownerId, TaskUpdateStatusDto dto);

    void deleteTask(Long taskId, Long ownerId);

    List<UserTasksReportDto> buildReport(Instant since);
}