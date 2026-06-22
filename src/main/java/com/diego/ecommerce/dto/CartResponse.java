package com.diego.ecommerce.dto;

import java.util.List;

public record CartResponse(Long id, List<CartItemResponse> items, Double total) {}
