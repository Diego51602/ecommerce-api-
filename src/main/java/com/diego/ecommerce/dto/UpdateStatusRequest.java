package com.diego.ecommerce.dto;

import com.diego.ecommerce.entity.OrderStatus;
import jakarta.validation.constraints.NotNull;

public record UpdateStatusRequest(@NotNull OrderStatus status) {}
