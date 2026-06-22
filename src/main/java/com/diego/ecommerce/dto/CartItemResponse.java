package com.diego.ecommerce.dto;

public record CartItemResponse(
        Long id,
        Long productId,
        String nombre,
        Double precio,
        Integer cantidad,
        Double subtotal
) {}
