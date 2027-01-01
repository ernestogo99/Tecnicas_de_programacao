package com.example.database.registration.application.dto;

import com.example.database.registration.domain.Adress;

import java.time.Instant;

public record CustomerResponseDTO(
        Long id,
        String email,
        String firstName,
        String lastName,
        Instant createdAt,
        Adress adress
) {
}
