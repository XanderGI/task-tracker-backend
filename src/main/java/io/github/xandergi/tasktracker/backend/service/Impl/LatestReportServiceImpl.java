package io.github.xandergi.tasktracker.backend.service.Impl;

import io.github.xandergi.tasktracker.backend.dto.request.LatestReportWriteDto;
import io.github.xandergi.tasktracker.backend.dto.response.LatestReportDto;
import io.github.xandergi.tasktracker.backend.entity.User;
import io.github.xandergi.tasktracker.backend.exception.ReportNotFoundException;
import io.github.xandergi.tasktracker.backend.exception.ReportOwnerNotFoundException;
import io.github.xandergi.tasktracker.backend.repository.LatestReportRepository;
import io.github.xandergi.tasktracker.backend.repository.UserRepository;
import io.github.xandergi.tasktracker.backend.service.LatestReportService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class LatestReportServiceImpl implements LatestReportService {

    private final UserRepository userRepository;
    private final LatestReportRepository reportRepository;


    @Override
    @Transactional
    public void saveLatestReport(LatestReportWriteDto dto) {
        User owner = userRepository.findUserByEmail(dto.email())
                .orElseThrow(() -> new ReportOwnerNotFoundException("Owner not found"));

        reportRepository.upsert(
                owner.getId(),
                dto.requestId(),
                dto.requestedAt(),
                dto.generatedAt(),
                dto.text()
        );
    }

    @Override
    @Transactional(readOnly = true)
    public LatestReportDto getLatestReport(Long userId) {
        return reportRepository.findById(userId)
                .map(report -> new LatestReportDto(report.getGeneratedAt(), report.getText()))
                .orElseThrow(() -> new ReportNotFoundException("Latest report not found"));
    }
}