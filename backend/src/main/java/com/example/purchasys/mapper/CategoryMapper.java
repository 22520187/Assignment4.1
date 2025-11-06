package com.example.purchasys.mapper;

import org.springframework.stereotype.Component;

import com.example.purchasys.dto.admin.category.CategoryRequest;
import com.example.purchasys.dto.admin.category.CategoryResponse;
import com.example.purchasys.entity.Categories;

@Component
public class CategoryMapper {
    
    public CategoryResponse toResponse(Categories category) {
        return CategoryResponse.builder()
        .categoryId(category.getCategoryId())
        .categoryName(category.getCategoryName())
        .description(category.getDescription())
        .productCount(category.getProducts() != null ? category.getProducts().size() : 0)
        .build();
    }

    public Categories toEntity(CategoryRequest request) {
        return Categories.builder()
        .categoryName(request.getCategoryName())
        .description(request.getDescription())
        .build();
    }

    public void updateEntity(Categories category, CategoryRequest request) {
        category.setCategoryName(request.getCategoryName());
        category.setDescription(request.getDescription());
    }
}
