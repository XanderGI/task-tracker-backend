package io.github.xandergi.tasktracker.backend.controller;

import io.github.xandergi.tasktracker.backend.dto.request.LatestReportWriteDto;
import io.github.xandergi.tasktracker.backend.dto.response.UserTasksReportDto;
import org.springframework.http.ResponseEntity;

import java.time.Instant;
import java.util.List;

public interface InternalController {

    ResponseEntity<List<UserTasksReportDto>> getTasksReport(Instant since);

    ResponseEntity<Void> saveLatestReport(LatestReportWriteDto dto);
}