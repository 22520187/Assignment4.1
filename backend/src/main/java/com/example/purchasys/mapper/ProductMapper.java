package com.example.purchasys.mapper;

import org.springframework.stereotype.Component;

import com.example.purchasys.dto.admin.product.ProductRequest;
import com.example.purchasys.dto.admin.product.ProductResponse;
import com.example.purchasys.entity.Brands;
import com.example.purchasys.entity.Categories;
import com.example.purchasys.entity.Products;

import java.sql.Timestamp;
import java.util.stream.Collectors;

@Component
public class ProductMapper {
    public ProductResponse toResponse(Products product) {
        return ProductResponse.builder()
        .productId(product.getProductId())
        .name(product.getName())
        .description(product.getDescription())
        .longDescription(product.getLongDescription())
        .price(product.getPrice())
        .stockQuantity(product.getStockQuantity())
        .categoryId(product.getCategory().getCategoryId())
        .categoryName(product.getCategory().getCategoryName())
        .brandId(product.getBrand().getBrandId())
        .brandName(product.getBrand().getBrandName())
        .createdAt(product.getCreatedAt().toString())
        .images(product.getProductImages() != null ?
            product.getProductImages().stream()
            .map(img -> ProductResponse.ProductImageDTO.builder()
                .imageId(img.getImageId())
                .imageUrl(img.getImageUrl())
                .isPrimary(img.getIsPrimary())
                .build())
            .collect(Collectors.toList()) : null)
        .colors(product.getProductColors() != null ?
            product.getProductColors().stream()
            .map(color -> ProductResponse.ProductColorDTO.builder()
                .productColorId(color.getProductColorId())
                .color(color.getColor())
                .colorCode(color.getColorCode())
                .stockQuantity(color.getStockQuantity())
                .build())
            .collect(Collectors.toList()) : null)
        .averageRating(4.5)
        .totalReviews(150L)
        .build();
    }

    public Products toEntity(ProductRequest request, Categories category, Brands brand) {
        return Products.builder()
        .name(request.getName())
        .description(request.getDescription())
        .longDescription(request.getLongDescription())
        .price(request.getPrice())
        .stockQuantity(request.getStockQuantity())
        .category(category)
        .brand(brand)
        .createdAt(new Timestamp(System.currentTimeMillis()))
        .build();
    }

    public void updateEntity(Products product, ProductRequest request, Categories category, Brands brand) {
        product.setName(request.getName());
        product.setDescription(request.getDescription());
        product.setLongDescription(request.getLongDescription());
        product.setPrice(request.getPrice());
        product.setStockQuantity(request.getStockQuantity());
        product.setCategory(category);
        product.setBrand(brand);
    }
}
