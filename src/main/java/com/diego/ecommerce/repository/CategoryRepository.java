package com.diego.ecommerce.repository;

import com.diego.ecommerce.entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepository extends JpaRepository<Category, Long> {
    boolean existsByNombre(String nombre);
}
