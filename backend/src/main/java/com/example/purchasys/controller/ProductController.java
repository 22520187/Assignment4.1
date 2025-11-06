package com.example.purchasys.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.purchasys.dto.admin.product.ProductRequest;
import com.example.purchasys.dto.admin.product.ProductResponse;
import com.example.purchasys.dto.admin.product.ProductStatsResponse;
import com.example.purchasys.dto.common.ApiResponse;
import com.example.purchasys.service.ProductService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping("/api/v1/products")
@RequiredArgsConstructor
@Slf4j
@Tag(name = "Product", description = "Product management APIs")
public class ProductController {
    private final ProductService productService;

    @GetMapping
    @Operation(summary = "Get all products")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<List<ProductResponse>>> getAllProducts() {
        try {
            List<ProductResponse> products = productService.getAllProducts();
            return ResponseEntity.ok(ApiResponse.success("All products fetched successfully", products));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(ApiResponse.error("Failed to fetch all products" + e.getMessage()));
        }
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get product by ID")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<ProductResponse>> getProductById(@PathVariable Long id) {
        try {
            ProductResponse product = productService.getProductById(id);
            return ResponseEntity.ok(ApiResponse.success("Product fetched successfully", product));
        } catch (Exception e) {
            log.error("Failed to fetch product by id: {}", id, e);
            return ResponseEntity.badRequest().body(ApiResponse.error("Failed to fetch product" + e.getMessage()));
        }
    }

    @GetMapping("/stats")
    @Operation(summary = "Get product stats")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<ProductStatsResponse>> getProductStats() {
        try {
            ProductStatsResponse stats = productService.getProductStats();
            return ResponseEntity.ok(ApiResponse.success("Product stats fetched successfully", stats));
        } catch (Exception e) {
            log.error("Failed to fetch product stats", e);
            return ResponseEntity.badRequest().body(ApiResponse.error("Failed to fetch product stats" + e.getMessage()));
        }
    }

    @PostMapping
    @Operation(summary = "Create new product")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<ProductResponse>> createProduct(@Valid @RequestBody ProductRequest request) {
        try {
            ProductResponse product = productService.createProduct(request);
            return ResponseEntity.ok(ApiResponse.success("Product created successfully", product));
        } catch (Exception e) {
            log.error("Failed to create product", e);
            return ResponseEntity.badRequest().body(ApiResponse.error("Failed to create product" + e.getMessage()));
        }
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update product by ID")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<ProductResponse>> updateProduct(@PathVariable Long id, @Valid @RequestBody ProductRequest request) {
        try {
            ProductResponse product = productService.updateProduct(id, request);
            return ResponseEntity.ok(ApiResponse.success("Product updated successfully", product));
        } catch (Exception e) {
            log.error("Failed to update product by id: {}", id, e);
            return ResponseEntity.badRequest().body(ApiResponse.error("Failed to update product" + e.getMessage()));
        }
    }   

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete product by ID")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<Void>> deleteProduct(@PathVariable Long id) {
        try {
            productService.deleteProduct(id);
            return ResponseEntity.ok(ApiResponse.success("Product deleted successfully", null));
        } catch (Exception e) {
            log.error("Failed to delete product by id: {}", id, e);
            return ResponseEntity.badRequest().body(ApiResponse.error("Failed to delete product" + e.getMessage()));
        }
    }
}
