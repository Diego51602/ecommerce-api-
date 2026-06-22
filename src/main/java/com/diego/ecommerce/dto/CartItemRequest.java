package com.diego.ecommerce.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public record CartItemRequest(
        @NotNull(message = "El producto es requerido") Long productId,
        @NotNull @Min(value = 1, message = "La cantidad debe ser al menos 1") Integer cantidad
) {}
