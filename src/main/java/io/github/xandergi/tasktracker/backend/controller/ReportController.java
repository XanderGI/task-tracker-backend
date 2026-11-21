package io.github.xandergi.tasktracker.backend.controller;

import io.github.xandergi.tasktracker.backend.dto.response.LatestReportDto;
import io.github.xandergi.tasktracker.backend.security.SecurityUser;
import org.springframework.http.ResponseEntity;

public interface ReportController {

    ResponseEntity<LatestReportDto> getLatestReport(SecurityUser principal);
}