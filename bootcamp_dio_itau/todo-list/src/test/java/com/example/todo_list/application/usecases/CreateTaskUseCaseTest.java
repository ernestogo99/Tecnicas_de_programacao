package com.example.todo_list.application.usecases;

import com.example.todo_list.application.dto.request.TaskRequestDTO;
import com.example.todo_list.domain.model.Task;
import com.example.todo_list.infra.repository.TaskRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.when;


@ExtendWith(MockitoExtension.class)
class CreateTaskUseCaseTest {
    @Mock
    TaskRepository repository;

    @InjectMocks
    CreateTaskUseCase createTaskUseCase;


    @Test
    void shouldCreateTask() {
        // given
        var taskRequestDTO = new TaskRequestDTO(
                "Test Task",
                "This is a test task"
        );
        when(repository.save(any(Task.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        // when
        var taskResponseDTO = createTaskUseCase.createTask(taskRequestDTO);

        // then
        assertNotNull(taskResponseDTO);
        assertEquals(taskRequestDTO.title(), taskResponseDTO.title());
        assertEquals(taskRequestDTO.description(), taskResponseDTO.description());
        verify(repository, times(1)).save(any(Task.class));
    }

}