package io.github.xandergi.tasktracker.backend.repository;

import io.github.xandergi.tasktracker.backend.entity.Task;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TaskRepository extends JpaRepository<Task, Long> {

    List<Task> findAllByOwner_Id(Long ownerId);
}