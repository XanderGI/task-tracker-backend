package io.github.xandergi.tasktracker.backend.controller.impl;

import io.github.xandergi.tasktracker.backend.controller.InternalController;
import io.github.xandergi.tasktracker.backend.dto.request.LatestReportWriteDto;
import io.github.xandergi.tasktracker.backend.dto.response.UserTasksReportDto;
import io.github.xandergi.tasktracker.backend.service.LatestReportService;
import io.github.xandergi.tasktracker.backend.service.TaskService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.util.List;

@RestController
@RequiredArgsConstructor
public class InternalControllerImpl implements InternalController {
    private final TaskService taskService;
    private final LatestReportService reportService;

    @Override
    @GetMapping("/internal/users/tasks")
    public ResponseEntity<List<UserTasksReportDto>> getTasksReport(
            @RequestParam Instant since) {
        List<UserTasksReportDto> report = taskService.buildReport(since);

        return ResponseEntity.ok(report);
    }

    @Override
    @PutMapping("/internal/reports/latest")
    public ResponseEntity<Void> saveLatestReport(
            @Valid @RequestBody LatestReportWriteDto dto) {
        reportService.saveLatestReport(dto);

        return ResponseEntity.noContent().build();
    }
}