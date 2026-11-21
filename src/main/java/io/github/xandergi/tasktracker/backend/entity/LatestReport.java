package io.github.xandergi.tasktracker.backend.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.Instant;
import java.util.UUID;

@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Entity
@Table(name = "latest_reports")
public class LatestReport {

    @Id
    @Column(name = "user_id", nullable = false)
    private Long userId;

    @Column(name = "request_id", nullable = false)
    private UUID requestId;

    @Column(name = "requested_at", nullable = false)
    private Instant requestedAt;

    @Column(name = "generated_at", nullable = false)
    private Instant generatedAt;

    @Column(name = "text", nullable = false, columnDefinition = "text")
    private String text;
}