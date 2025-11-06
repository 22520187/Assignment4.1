package com.example.purchasys.dto.admin.product;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description="Product request for create and update")
public class ProductRequest {
    
    @NotBlank(message = "Product name is required")
    @Size(max = 200, message = "Product name must be less than 200 characters")
    @Schema(description="Product name", example="iPhone 15")
    private String name;

    @Schema(description="Product short description", example="The latest iPhone model with advanced features")
    private String description;

    @Schema(description="Product long description", example="Detailed specifications and features...")
    private String longDescription;

    @NotNull(message = "Price is required")
    @DecimalMin(value = "0.0", inclusive = false, message = "Price must be greater than 0")
    @Schema(description="Product price", example="21990000")
    private BigDecimal price;

    @NotNull(message = "Stock quantity is required")
    @Min(value = 0, message = "Stock quantity must be greater than or equal to 0")
    @Schema(description="Stock quantity", example="100")
    private Long stockQuantity;

    @NotNull(message = "Category ID is required")
    @Schema(description="Category ID", example="1")
    private Long categoryId;

    @NotNull(message = "Brand ID is required")
    @Schema(description="Brand ID", example="1")
    private Long brandId;
}
