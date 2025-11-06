package com.example.purchasys.service;

import java.util.List;

import com.example.purchasys.dto.admin.product.ProductRequest;
import com.example.purchasys.dto.admin.product.ProductResponse;
import com.example.purchasys.dto.admin.product.ProductStatsResponse;

public interface ProductService {

    List<ProductResponse> getAllProducts();

    ProductResponse getProductById(Long productId);

    ProductResponse createProduct(ProductRequest request);

    ProductResponse updateProduct(Long productId, ProductRequest request);

    void deleteProduct(Long productId);

    ProductStatsResponse getProductStats();

    List<ProductResponse> getLowStockProducts(Long threshold);

}
