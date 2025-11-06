package com.example.purchasys.dto.admin.category;

import lombok.Data;
import lombok.Builder;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import io.swagger.v3.oas.annotations.media.Schema;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Category stats response")
public class CategoryStatsResponse {

    @Schema(description = "Total categories", example = "100")
    private Long totalCategories;

    @Schema(description = "Category with products", example = "8")
    private Long categoryWithProducts;

    @Schema(description = "Empty categories", example = "2")
    private Long emptyCategories;
    
}
