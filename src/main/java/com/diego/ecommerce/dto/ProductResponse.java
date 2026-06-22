package com.diego.ecommerce.dto;

public record ProductResponse(
        Long id,
        String nombre,
        String descripcion,
        Double precio,
        Integer stock,
        String imagenUrl,
        Long categoriaId,
        String categoriaNombre
) {}
