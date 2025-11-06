package com.example.purchasys.service;

import java.util.List;

import com.example.purchasys.dto.admin.category.CategoryRequest;
import com.example.purchasys.dto.admin.category.CategoryResponse;
import com.example.purchasys.dto.admin.category.CategoryStatsResponse;

public interface CategoryService {
    List<CategoryResponse> getAllCategories();
    CategoryResponse getCategoryById(Long categoryId);
    CategoryResponse createCategory(CategoryRequest request);
    CategoryResponse updateCategory(Long categoryId, CategoryRequest request);
    void deleteCategory(Long categoryId);
    CategoryStatsResponse getCategoryStats();
}
