package com.example.database.registration.application.dto;

import com.example.database.registration.domain.Adress;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record CustomerRequestDTO(
        @Email
        @NotBlank
        String email,

        @NotBlank
        String firstName,

        String lastName,

        Adress adress
) {
}
