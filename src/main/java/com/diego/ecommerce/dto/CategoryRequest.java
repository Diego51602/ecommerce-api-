package com.diego.ecommerce.dto;

import jakarta.validation.constraints.NotBlank;

public record CategoryRequest(@NotBlank(message = "El nombre es requerido") String nombre) {}
