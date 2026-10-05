package io.github.xandergi.tasktracker.backend.repository;

import io.github.xandergi.tasktracker.backend.entity.Task;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface TaskRepository extends JpaRepository<Task, Long> {

    List<Task> findAllByOwner_Id(Long ownerId);

    Optional<Task> findByIdAndOwner_Id(Long taskId, Long ownerId);
}