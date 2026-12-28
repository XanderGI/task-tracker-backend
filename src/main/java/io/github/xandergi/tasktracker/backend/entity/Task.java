package io.github.xandergi.tasktracker.backend.entity;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;

import java.time.Instant;

@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Getter
@Entity
@Table(name = "tasks")
public class Task {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 256)
    private String title;

    @Column(length = 512)
    private String text;

    @Column(name = "is_finished", nullable = false)
    private boolean isFinished = false;

    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt;

    @Column(name = "finished_at")
    private Instant finishedAt;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_id", nullable = false)
    private User owner;

    public Task(String title, String text, User owner) {
        this.title = title;
        this.text = text;
        this.owner = owner;
    }

    public void editTitleAndText(String title, String text) {
        this.title = title;
        this.text = text;
    }

    public void markFinished() {
        if (!this.isFinished) {
            this.finishedAt = Instant.now();
        }

        this.isFinished = true;
    }

    public void markUnfinished() {
        this.isFinished = false;
        this.finishedAt = null;
    }
}