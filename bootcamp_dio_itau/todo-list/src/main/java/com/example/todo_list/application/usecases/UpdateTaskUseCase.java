package com.example.todo_list.application.usecases;


import com.example.todo_list.application.dto.request.TaskUpdateDTO;
import com.example.todo_list.application.dto.response.TaskResponseDTO;
import com.example.todo_list.domain.enums.TaskStatus;
import com.example.todo_list.domain.exception.TaskNotFoundException;
import com.example.todo_list.domain.model.Task;
import com.example.todo_list.infra.repository.TaskRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class UpdateTaskUseCase {
    private final TaskRepository taskRepository;


    public UpdateTaskUseCase(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    public TaskResponseDTO updateTask(Long id, TaskUpdateDTO taskUpdateDTO) {
        var task=this.findTaskById(id);
        task.setTitle(taskUpdateDTO.title());
        task.setDescription(taskUpdateDTO.description());
        task.setStatus(taskUpdateDTO.status());
        var savedTask = this.taskRepository.save(task);
        return TaskResponseDTO.fromEntity(savedTask);
    }

    public TaskResponseDTO finishTask(Long id){
        var task=this.findTaskById(id);
        task.setStatus(TaskStatus.COMPLETED);
        task.setFinishedAt(LocalDateTime.now());
        var savedTask=this.taskRepository.save(task);
        return TaskResponseDTO.fromEntity(savedTask);
    }

    private Task findTaskById(Long id){
        return  this.taskRepository.findById(id)
                .orElseThrow(() -> new TaskNotFoundException("Task not found with id: " + id));
    }


}
