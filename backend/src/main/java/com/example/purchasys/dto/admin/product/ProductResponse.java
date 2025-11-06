package com.example.purchasys.dto.admin.product;

import java.math.BigDecimal;
import java.util.List;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description="Product response DTO")
public class ProductResponse {
    
    @Schema(description="Product ID", example="1")
    private Long productId;

    @Schema(description="Product name", example="iPhone 15")
    private String name;

    @Schema(description="Product short description", example="The latest iPhone model with advanced features")
    private String description;

    @Schema(description="Product long description", example="Detailed specifications and features...")
    private String longDescription;

    @Schema(description="Product price", example="21990000")
    private BigDecimal price;

    @Schema(description="Stock quantity", example="100")
    private Long stockQuantity;

    @Schema(description="Category ID", example="1")
    private Long categoryId;

    @Schema(description="Category name", example="Điện thoại")
    private String categoryName;

    @Schema(description="Brand ID", example="1")
    private Long brandId;

    @Schema(description="Brand name", example="Apple")
    private String brandName;

    @Schema(description="Product creation timestamp", example="2024-01-01T12:00:00Z")
    private String createdAt;

    @Schema(description="Product images")
    private List<ProductImageDTO> images;

    @Schema(description="Product color")
    private List<ProductColorDTO> colors;

    @Schema(description="Average rating", example="4.5")
    private Double averageRating;

    @Schema(description="Total number of reviews", example="150")
    private Long totalReviews;

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class ProductImageDTO {
        private Long imageId;
        private String imageUrl;
        private String isPrimary;
    }
    
    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class ProductColorDTO {
        private Long productColorId;
        private String color;
        private String colorCode;
        private Long stockQuantity;
    }

}

