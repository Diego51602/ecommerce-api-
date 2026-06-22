package com.diego.ecommerce.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record LoginRequest(
        @Email(message = "Email inválido") @NotBlank String email,
        @NotBlank(message = "La contraseña es requerida") String password
) {}
