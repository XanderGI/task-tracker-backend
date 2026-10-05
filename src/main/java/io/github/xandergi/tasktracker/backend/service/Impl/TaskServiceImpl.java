package io.github.xandergi.tasktracker.backend.service.Impl;

import io.github.xandergi.tasktracker.backend.dto.TaskCreateDto;
import io.github.xandergi.tasktracker.backend.dto.TaskEditDto;
import io.github.xandergi.tasktracker.backend.dto.TaskResponseDto;
import io.github.xandergi.tasktracker.backend.dto.TaskUpdateStatusDto;
import io.github.xandergi.tasktracker.backend.entity.Task;
import io.github.xandergi.tasktracker.backend.entity.User;
import io.github.xandergi.tasktracker.backend.exception.TaskNotFoundException;
import io.github.xandergi.tasktracker.backend.exception.UserNotFoundException;
import io.github.xandergi.tasktracker.backend.mapper.TaskMapper;
import io.github.xandergi.tasktracker.backend.repository.TaskRepository;
import io.github.xandergi.tasktracker.backend.repository.UserRepository;
import io.github.xandergi.tasktracker.backend.service.TaskService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class TaskServiceImpl implements TaskService {
    private final UserRepository userRepository;
    private final TaskRepository taskRepository;
    private final TaskMapper mapper;

    @Override
    @Transactional
    public TaskResponseDto createTask(Long ownerId, TaskCreateDto dto) {
        User user = userRepository.findById(ownerId)
                .orElseThrow(() -> new UserNotFoundException(ownerId, "User not found"));

        Task task = taskRepository.save(new Task(
                dto.title(),
                dto.text(),
                user
        ));

        log.info("Task '{}' created (id={}) by user_id={}", task.getTitle(), task.getId(), user.getId());

        return mapper.toResponse(task);
    }

    @Override
    @Transactional(readOnly = true)
    public List<TaskResponseDto> getTaskList(Long ownerId) {
        List<Task> tasks = taskRepository.findAllByOwner_Id(ownerId);

        return tasks.stream()
                .map(mapper::toResponse)
                .toList();
    }

    @Override
    @Transactional
    public TaskResponseDto editTask(Long taskId, Long ownerId, TaskEditDto dto) {
        Task task = getOwnedTaskOrThrow(taskId, ownerId);

        task.editTitleAndText(dto.title(), dto.text());

        return mapper.toResponse(task);
    }

    @Override
    @Transactional
    public TaskResponseDto updateStatusTask(Long taskId, Long ownerId, TaskUpdateStatusDto dto) {
        Task task = getOwnedTaskOrThrow(taskId, ownerId);

        if (dto.done()) {
            task.markFinished();
        } else {
            task.markUnfinished();
        }

        return mapper.toResponse(task);
    }

    @Override
    @Transactional
    public void deleteTask(Long taskId, Long ownerId) {
        Task task = getOwnedTaskOrThrow(taskId, ownerId);

        taskRepository.delete(task);
    }

    private Task getOwnedTaskOrThrow(Long taskId, Long ownerId) {
        return taskRepository.findByIdAndOwner_Id(taskId, ownerId)
                .orElseThrow(() -> new TaskNotFoundException(taskId, ownerId, "Task not found"));
    }
}