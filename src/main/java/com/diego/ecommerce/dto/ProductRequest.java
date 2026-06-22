package com.diego.ecommerce.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record ProductRequest(
        @NotBlank(message = "El nombre es requerido") String nombre,
        String descripcion,
        @NotNull @Positive(message = "El precio debe ser positivo") Double precio,
        @NotNull @Min(value = 0, message = "El stock no puede ser negativo") Integer stock,
        String imagenUrl,
        @NotNull(message = "La categoría es requerida") Long categoryId
) {}
