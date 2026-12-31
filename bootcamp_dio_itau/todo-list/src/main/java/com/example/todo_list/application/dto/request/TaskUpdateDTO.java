package com.example.todo_list.application.dto.request;

import com.example.todo_list.domain.enums.TaskStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record TaskUpdateDTO(

        @NotBlank
        String title,

        @NotBlank
        String description,

        @NotNull
        TaskStatus status
) {
}
