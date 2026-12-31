package com.example.todo_list.application.dto.response;

import com.example.todo_list.domain.enums.TaskStatus;
import com.example.todo_list.domain.model.Task;

import java.time.LocalDateTime;

public record TaskResponseDTO(
        Long id,
        String title,
        String description,
        TaskStatus status,
        LocalDateTime createdAt,
        LocalDateTime finishedAt
) {

    public static TaskResponseDTO fromEntity(Task task) {
        return new TaskResponseDTO(
                task.getId(),
                task.getTitle(),
                task.getDescription(),
                task.getStatus(),
                task.getCreatedAt(),
                task.getFinishedAt()
        );
    }
}
