package com.diego.ecommerce.dto;

import java.util.List;

public record OrderResponse(
        Long id,
        String userEmail,
        List<OrderItemResponse> items,
        Double total,
        String status,
        String fecha
) {}
