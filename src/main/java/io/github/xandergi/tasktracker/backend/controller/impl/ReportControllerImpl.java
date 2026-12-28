package io.github.xandergi.tasktracker.backend.controller.impl;

import io.github.xandergi.tasktracker.backend.controller.ReportController;
import io.github.xandergi.tasktracker.backend.dto.response.LatestReportDto;
import io.github.xandergi.tasktracker.backend.security.SecurityUser;
import io.github.xandergi.tasktracker.backend.service.LatestReportService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class ReportControllerImpl implements ReportController {
    private final LatestReportService reportService;

    @Override
    @GetMapping("/reports/latest")
    public ResponseEntity<LatestReportDto> getLatestReport(
            @AuthenticationPrincipal SecurityUser principal) {
        LatestReportDto response = reportService.getLatestReport(principal.getId());

        return ResponseEntity.ok(response);
    }
}