package io.github.xandergi.tasktracker.backend.repository;

import io.github.xandergi.tasktracker.backend.entity.LatestReport;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

import java.time.Instant;
import java.util.UUID;

public interface LatestReportRepository extends JpaRepository<LatestReport, Long> {

    @Modifying
    @Query(value = """
            INSERT INTO latest_reports AS current_report
            (user_id, request_id, requested_at, generated_at, text)
            VALUES
            (:userId, :requestId, :requestedAt, :generatedAt, :text)
            ON CONFLICT (user_id) DO UPDATE
            SET request_id = excluded.request_id,
                requested_at = excluded.requested_at,
                generated_at = excluded.generated_at,
                text = excluded.text
            WHERE current_report.request_id <> EXCLUDED.request_id
                AND current_report.requested_at < EXCLUDED.requested_at
            """, nativeQuery = true)
    int upsert(Long userId, UUID requestId, Instant requestedAt, Instant generatedAt, String text);
}