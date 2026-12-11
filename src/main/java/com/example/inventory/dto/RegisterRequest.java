package com.example.inventory.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record RegisterRequest(
        @NotBlank(message = "username must not be blank") String username,
        @NotBlank(message = "password must not be blank")
        @Size(min = 8, message = "password must be at least 8 characters") String password) {
}
