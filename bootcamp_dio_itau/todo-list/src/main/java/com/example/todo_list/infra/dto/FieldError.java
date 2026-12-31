package com.example.todo_list.infra.dto;

public record FieldError(
        String field,
        String status
) {
}
