package com.example.todo_list.application.usecases;


import com.example.todo_list.application.dto.request.TaskRequestDTO;
import com.example.todo_list.application.dto.response.TaskResponseDTO;
import com.example.todo_list.domain.model.Task;
import com.example.todo_list.infra.repository.TaskRepository;
import org.springframework.stereotype.Service;

@Service
public class CreateTaskUseCase {

    private final TaskRepository taskRepository;

    public CreateTaskUseCase(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    public TaskResponseDTO createTask(TaskRequestDTO taskRequestDTO) {
        var task= new Task(
                taskRequestDTO.title(),
                taskRequestDTO.description()
        );
        var savedTask = this.taskRepository.save(task);
        return TaskResponseDTO.fromEntity(savedTask);
    }

}
