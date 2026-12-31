package com.example.todo_list.infra.http;


import com.example.todo_list.application.dto.request.TaskRequestDTO;
import com.example.todo_list.application.dto.request.TaskUpdateDTO;
import com.example.todo_list.application.dto.response.TaskResponseDTO;
import com.example.todo_list.application.usecases.*;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tasks")
@Tag(name="Tasks")
public class TaskController {
    private final GetTasksUseCase getTasksUseCase;
    private final GetTaskByIdUseCase getTaskByIdUseCase;
    private final DeleteTaskUseCase deleteTaskUseCase;
    private final CreateTaskUseCase createTaskUseCase;
    private final UpdateTaskUseCase updateTaskUseCase;

    public TaskController(GetTasksUseCase getTasksUseCase, GetTaskByIdUseCase getTaskByIdUseCase, DeleteTaskUseCase deleteTaskUseCase, CreateTaskUseCase createTaskUseCase, UpdateTaskUseCase updateTaskUseCase) {
        this.getTasksUseCase = getTasksUseCase;
        this.getTaskByIdUseCase = getTaskByIdUseCase;
        this.deleteTaskUseCase = deleteTaskUseCase;
        this.createTaskUseCase = createTaskUseCase;
        this.updateTaskUseCase = updateTaskUseCase;
    }


    @PostMapping
    public ResponseEntity<TaskResponseDTO> createTask(@RequestBody @Valid TaskRequestDTO taskRequestDTO) {
        var taskResponseDTO = this.createTaskUseCase.createTask(taskRequestDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(taskResponseDTO);
    }

    @GetMapping
    public ResponseEntity<List<TaskResponseDTO>> getAllTasks(){
        return ResponseEntity.ok(this.getTasksUseCase.getAllTasks());
    }

    @GetMapping("/{id}")
    public ResponseEntity<TaskResponseDTO> getTaskById(@PathVariable Long id){
        var taskResponseDTO=this.getTaskByIdUseCase.getTaskById(id);
        return ResponseEntity.ok(taskResponseDTO);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTaskById(@PathVariable Long id){
        this.deleteTaskUseCase.deleteTask(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<TaskResponseDTO> updateTaskById(@PathVariable Long id, @RequestBody @Valid TaskUpdateDTO taskUpdateDTO){
        TaskResponseDTO response=this.updateTaskUseCase.updateTask(id,taskUpdateDTO);
        return ResponseEntity.ok(response);
    }

    @PatchMapping("/finish/{id}")
    public ResponseEntity<TaskResponseDTO> finishTaskById(@PathVariable Long id){
        TaskResponseDTO response=this.updateTaskUseCase.finishTask(id);
        return  ResponseEntity.ok(response);
    }

}
