package io.github.xandergi.tasktracker.backend.dto.response;

import java.util.List;

public record UserTasksReportDto(
        String email,
        List<TaskReportDto> completedTasks,
        List<TaskReportDto> pendingTasks
) {
}