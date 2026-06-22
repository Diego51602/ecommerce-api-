package com.diego.ecommerce.dto;

public record AuthResponse(String token, String nombre, String email, String role) {}
