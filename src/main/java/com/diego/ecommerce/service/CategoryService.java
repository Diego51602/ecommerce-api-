package com.diego.ecommerce.service;

import com.diego.ecommerce.dto.CategoryRequest;
import com.diego.ecommerce.entity.Category;
import com.diego.ecommerce.repository.CategoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoryService {

    private final CategoryRepository categoryRepository;

    public List<Category> getAll() {
        return categoryRepository.findAll();
    }

    public Category create(CategoryRequest request) {
        if (categoryRepository.existsByNombre(request.nombre())) {
            throw new RuntimeException("La categoría ya existe");
        }
        Category category = Category.builder().nombre(request.nombre()).build();
        return categoryRepository.save(category);
    }
}
