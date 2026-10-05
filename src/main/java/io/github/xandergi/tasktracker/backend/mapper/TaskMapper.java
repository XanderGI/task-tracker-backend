package io.github.xandergi.tasktracker.backend.mapper;

import io.github.xandergi.tasktracker.backend.dto.TaskResponseDto;
import io.github.xandergi.tasktracker.backend.entity.Task;
import org.springframework.stereotype.Component;

@Component
public class TaskMapper {

    public TaskResponseDto toResponse(Task task) {
        return new TaskResponseDto(
                task.getId(),
                task.getTitle(),
                task.getText(),
                task.isFinished(),
                task.getFinishedAt()
        );
    }
}