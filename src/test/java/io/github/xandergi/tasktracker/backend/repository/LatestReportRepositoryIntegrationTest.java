package io.github.xandergi.tasktracker.backend.repository;

import io.github.xandergi.tasktracker.backend.config.PostgresTestConfig;
import io.github.xandergi.tasktracker.backend.entity.LatestReport;
import io.github.xandergi.tasktracker.backend.entity.User;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase;
import org.springframework.context.annotation.Import;
import org.springframework.test.context.ActiveProfiles;

import java.time.Instant;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
@Import(PostgresTestConfig.class)
@ActiveProfiles("test")
@AutoConfigureTestDatabase(
        replace = AutoConfigureTestDatabase.Replace.NONE
)
public class LatestReportRepositoryIntegrationTest {

    @Autowired
    private LatestReportRepository reportRepository;

    @Autowired
    private UserRepository userRepository;

    @Test
    void shouldReplaceReportWhenNewerRequestArrives() {
        User user = userRepository.saveAndFlush(
                new User("report-test@example.com", "unused-password")
        );

        UUID originalRequestId = UUID.randomUUID();
        Instant originalRequestedAt = Instant.parse("2026-12-25T10:00:00Z");
        Instant originalGeneratedAt = Instant.parse("2026-12-25T10:12:00Z");
        String originalText = "Первоначальный отчёт";

        reportRepository.upsert(
                user.getId(),
                originalRequestId,
                originalRequestedAt,
                originalGeneratedAt,
                originalText
        );

        UUID newRequestId = UUID.randomUUID();
        Instant newRequestedAt = Instant.parse("2026-12-25T10:05:00Z");
        Instant newGeneratedAt = Instant.parse("2026-12-25T10:06:00Z");
        String newText = "Новый отчёт";

        reportRepository.upsert(
                user.getId(),
                newRequestId,
                newRequestedAt,
                newGeneratedAt,
                newText
        );

        LatestReport actualReport = reportRepository
                .findById(user.getId())
                .orElseThrow();

        assertThat(actualReport.getRequestId()).isEqualTo(newRequestId);
        assertThat(actualReport.getRequestedAt()).isEqualTo(newRequestedAt);
        assertThat(actualReport.getGeneratedAt()).isEqualTo(newGeneratedAt);
        assertThat(actualReport.getText()).isEqualTo(newText);
    }

    @Test
    void shouldNotReplaceReportWhenNewerRequestArrives() {
        User user = userRepository.saveAndFlush(
                new User("report-test@example.com", "unused-password")
        );

        UUID originalRequestId = UUID.randomUUID();
        Instant originalRequestedAt = Instant.parse("2026-12-25T10:00:00Z");
        Instant originalGeneratedAt = Instant.parse("2026-12-25T10:12:00Z");
        String originalText = "Первоначальный отчёт";

        reportRepository.upsert(
                user.getId(),
                originalRequestId,
                originalRequestedAt,
                originalGeneratedAt,
                originalText
        );

        Instant newRequestedAt = Instant.parse("2026-12-25T10:05:00Z");
        Instant newGeneratedAt = Instant.parse("2026-12-25T10:06:00Z");
        String newText = "Новый отчёт";

        int actualCount = reportRepository.upsert(
                user.getId(),
                originalRequestId,
                newRequestedAt,
                newGeneratedAt,
                newText
        );

        LatestReport actualReport = reportRepository
                .findById(user.getId())
                .orElseThrow();

        assertThat(actualCount).isEqualTo(0);
        assertThat(actualReport.getRequestId()).isEqualTo(originalRequestId);
        assertThat(actualReport.getRequestedAt()).isEqualTo(originalRequestedAt);
        assertThat(actualReport.getGeneratedAt()).isEqualTo(originalGeneratedAt);
        assertThat(actualReport.getText()).isEqualTo(originalText);
    }
}