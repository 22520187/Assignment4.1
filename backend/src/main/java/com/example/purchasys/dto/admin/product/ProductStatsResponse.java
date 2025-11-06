package com.example.purchasys.dto.admin.product;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description="Product statistics response DTO")
public class ProductStatsResponse {
    
    @Schema(description="Total number of products", example="200")
    private Long totalProducts;

    @Schema(description="Product in stock", example="150")
    private Long productsInStock;

    @Schema(description="Out of stock products", example="50")
    private Long outOfStockProducts;

    @Schema(description="Total inventory value", example="4500000000")
    private String totalInventoryValue;

    @Schema(description="Low stock products (less than threshold)", example="20")
    private Long lowStockProducts;
    
}
