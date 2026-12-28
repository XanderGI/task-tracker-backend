package io.github.xandergi.tasktracker.backend.service;

import io.github.xandergi.tasktracker.backend.dto.request.LatestReportWriteDto;
import io.github.xandergi.tasktracker.backend.dto.response.LatestReportDto;

public interface LatestReportService {

    void saveLatestReport(LatestReportWriteDto dto);

    LatestReportDto getLatestReport(Long userId);
}