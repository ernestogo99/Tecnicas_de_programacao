package com.example.database.registration.infra.http.dto;

public record FieldError(
        String field,
        String status
) {
}
