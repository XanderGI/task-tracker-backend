package io.github.xandergi.tasktracker.backend.service;

import io.github.xandergi.tasktracker.backend.dto.request.LatestReportWriteDto;
import io.github.xandergi.tasktracker.backend.dto.response.LatestReportDto;

import java.util.Optional;

public interface LatestReportService {

    void saveLatestReport(LatestReportWriteDto dto);

    Optional<LatestReportDto> getLatestReport(Long userId);
}