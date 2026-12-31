package com.example.todo_list.application.usecases;

import com.example.todo_list.application.dto.response.TaskResponseDTO;
import com.example.todo_list.domain.exception.TaskNotFoundException;
import com.example.todo_list.infra.repository.TaskRepository;
import org.springframework.stereotype.Service;

@Service
public class GetTaskByIdUseCase {

    private final TaskRepository taskRepository;

    public GetTaskByIdUseCase(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    public TaskResponseDTO getTaskById(Long id) {
        var task = this.taskRepository.findById(id)
                .orElseThrow(() -> new TaskNotFoundException("Task not found with id: " + id));
        return TaskResponseDTO.fromEntity(task);
    }
}
