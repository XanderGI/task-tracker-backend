package io.github.xandergi.tasktracker.backend.repository;

import io.github.xandergi.tasktracker.backend.entity.Task;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TaskRepository extends JpaRepository<Task, Long> {
}