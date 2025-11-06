package com.example.purchasys.service.impl;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.purchasys.dto.admin.category.CategoryRequest;
import com.example.purchasys.dto.admin.category.CategoryResponse;
import com.example.purchasys.dto.admin.category.CategoryStatsResponse;
import com.example.purchasys.entity.Categories;
import com.example.purchasys.mapper.CategoryMapper;
import com.example.purchasys.repository.CategoriesRepository;
import com.example.purchasys.service.CategoryService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@RequiredArgsConstructor
@Transactional
@Slf4j
public class CategoryServiceImpl implements CategoryService {

    private final CategoriesRepository categoriesRepository;
    private final CategoryMapper categoryMapper;

    @Override
    @Transactional(readOnly = true)
    public List<CategoryResponse> getAllCategories() {
        log.info("Fetching all categories");
        return categoriesRepository.findAll().stream()
                .map(categoryMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public CategoryResponse getCategoryById(Long categoryId) {
        log.info("Fetching category by id: {}", categoryId);
        Categories category = categoriesRepository.findById(categoryId)
                .orElseThrow(() -> new RuntimeException("Category not found with id: " + categoryId));
        return categoryMapper.toResponse(category);
    }

    @Override
    public CategoryResponse createCategory(CategoryRequest request) {
        log.info("Creating category: {}", request.getCategoryName());

        if (categoriesRepository.existsByCategoryName(request.getCategoryName())) {
            throw new RuntimeException("Category name already exists");
        }

        Categories category = categoryMapper.toEntity(request);
        Categories savedCategory = categoriesRepository.save(category);

        log.info("Category created successfully with id: {}", savedCategory.getCategoryId());
        return categoryMapper.toResponse(savedCategory);
    }

    @Override
    public CategoryResponse updateCategory(Long categoryId, CategoryRequest request) {
        log.info("Updating category: {}", categoryId);
        Categories category = categoriesRepository.findById(categoryId)
                .orElseThrow(() -> new RuntimeException("Category not found with id: " + categoryId));

        // Kiểm tra tên trùng (nếu đổi tên)
        if (!category.getCategoryName().equals(request.getCategoryName())) {
            if (categoriesRepository.existsByCategoryName(request.getCategoryName())) {
                throw new RuntimeException("Category name already exists");
            }
        }

        categoryMapper.updateEntity(category, request);
        Categories updatedCategory = categoriesRepository.save(category);

        log.info("Category updated successfully with id: {}", updatedCategory.getCategoryId());
        return categoryMapper.toResponse(updatedCategory);
    }

    @Override
    public void deleteCategory(Long categoryId) {
        log.info("Deleting category: {}", categoryId);

        Categories category = categoriesRepository.findById(categoryId)
                .orElseThrow(() -> new RuntimeException("Category not found with id: " + categoryId));
        categoriesRepository.delete(category);
        log.info("Category deleted successfully with id: {}", categoryId);

        // Kiểm tra có sản phẩm không
        if (category.getProducts() != null && !category.getProducts().isEmpty()) {
            throw new RuntimeException("Category has products, cannot delete");
        }

        categoriesRepository.delete(category);
        log.info("Category deleted successfully with id: {}", categoryId);
    }

    @Override
    @Transactional(readOnly = true)
    public CategoryStatsResponse getCategoryStats() {
        log.info("Getting category stats");

        long totalCategories = categoriesRepository.count();
        List<Categories> categories = categoriesRepository.findAll();

        long categoryWithProducts = categories.stream()
                .filter(category -> category.getProducts() != null && !category.getProducts().isEmpty())
                .count();

        long emptyCategories = totalCategories - categoryWithProducts;

        return CategoryStatsResponse.builder()
        .totalCategories(totalCategories)
        .categoryWithProducts(categoryWithProducts)
        .emptyCategories(emptyCategories)
        .build();
    }
}
