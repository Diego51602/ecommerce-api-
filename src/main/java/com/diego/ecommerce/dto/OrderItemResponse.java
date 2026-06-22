package com.diego.ecommerce.dto;

public record OrderItemResponse(
        Long productId,
        String nombre,
        Integer cantidad,
        Double precioUnitario,
        Double subtotal
) {}
