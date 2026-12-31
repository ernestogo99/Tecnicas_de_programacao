package com.example.todo_list.application.dto.request;

import jakarta.validation.constraints.NotBlank;

public record TaskRequestDTO(

        @NotBlank
        String title,

        @NotBlank
        String description
) {
}
