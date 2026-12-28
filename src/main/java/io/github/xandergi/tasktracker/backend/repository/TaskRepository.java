package io.github.xandergi.tasktracker.backend.repository;

import io.github.xandergi.tasktracker.backend.entity.Task;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.Instant;
import java.util.List;
import java.util.Optional;

public interface TaskRepository extends JpaRepository<Task, Long> {

    List<Task> findAllByOwner_IdOrderByCreatedAtDesc(Long ownerId);

    Optional<Task> findByIdAndOwner_Id(Long taskId, Long ownerId);

    @Query("""
            SELECT t FROM Task t
            JOIN FETCH t.owner
            WHERE t.isFinished = FALSE OR 
                        (t.isFinished = TRUE AND t.finishedAt >= :since)
            """)
    List<Task> findTasksForReport(@Param("since") Instant since);
}