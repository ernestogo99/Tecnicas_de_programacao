package com.example.todo_list.application.usecases;


import com.example.todo_list.application.dto.response.TaskResponseDTO;
import com.example.todo_list.infra.repository.TaskRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GetTasksUseCase {

    private final TaskRepository taskRepository;

    public GetTasksUseCase(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    public List<TaskResponseDTO> getAllTasks() {
        var tasks = this.taskRepository.findAll();
        return tasks.stream()
                .map(TaskResponseDTO::fromEntity)
                .toList();
    }
}
