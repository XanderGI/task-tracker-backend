package io.github.xandergi.tasktracker.backend.controller.impl;

import io.github.xandergi.tasktracker.backend.controller.InternalController;
import io.github.xandergi.tasktracker.backend.dto.response.UserTasksReportDto;
import io.github.xandergi.tasktracker.backend.service.TaskService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.Instant;
import java.util.List;

@RestController
@RequiredArgsConstructor
public class InternalControllerImpl implements InternalController {
    private final TaskService taskService;


    @Override
    @GetMapping("/internal/users/tasks")
    public ResponseEntity<List<UserTasksReportDto>> getTasksReport(
            @RequestParam Instant since) {
        List<UserTasksReportDto> report = taskService.buildReport(since);

        return ResponseEntity.ok(report);
    }
}