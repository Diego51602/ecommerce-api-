package com.diego.ecommerce.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record RegisterRequest(
        @NotBlank(message = "El nombre es requerido") String nombre,
        @Email(message = "Email inválido") @NotBlank(message = "El email es requerido") String email,
        @NotBlank @Size(min = 6, message = "La contraseña debe tener mínimo 6 caracteres") String password
) {}
