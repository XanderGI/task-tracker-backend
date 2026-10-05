package io.github.xandergi.tasktracker.backend.service.Impl;

import io.github.xandergi.tasktracker.backend.mapper.TaskMapper;
import io.github.xandergi.tasktracker.backend.dto.TaskCreateDto;
import io.github.xandergi.tasktracker.backend.dto.TaskResponseDto;
import io.github.xandergi.tasktracker.backend.entity.Task;
import io.github.xandergi.tasktracker.backend.entity.User;
import io.github.xandergi.tasktracker.backend.exception.UserNotFoundException;
import io.github.xandergi.tasktracker.backend.repository.TaskRepository;
import io.github.xandergi.tasktracker.backend.repository.UserRepository;
import io.github.xandergi.tasktracker.backend.service.TaskService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class TaskServiceImpl implements TaskService {
    private final UserRepository userRepository;
    private final TaskRepository taskRepository;
    private final TaskMapper mapper;

    @Override
    public TaskResponseDto createTask(Long ownerId, TaskCreateDto dto) {
        User user = userRepository.findById(ownerId)
                .orElseThrow(() -> new UserNotFoundException("User not found"));

        Task task = taskRepository.save(new Task(
                dto.title(),
                dto.text(),
                user
        ));

        log.info("Task '{}' created (id={}) by user_id={}", task.getTitle(), task.getId(), user.getId());

        return mapper.toResponse(task);
    }

    @Override
    public List<TaskResponseDto> getTaskList(Long ownerId) {
        List<Task> tasks = taskRepository.findAllByOwner_Id(ownerId);

        return tasks.stream()
                .map(mapper::toResponse)
                .toList();
    }
}