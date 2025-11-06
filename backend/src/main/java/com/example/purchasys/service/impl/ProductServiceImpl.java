package com.example.purchasys.service.impl;

import java.math.BigDecimal;
import java.text.NumberFormat;
import java.util.List;
import java.util.Locale;
import java.util.stream.Collectors;

import org.springframework.cglib.core.Local;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.purchasys.dto.admin.product.ProductResponse;
import com.example.purchasys.dto.admin.product.ProductRequest;
import com.example.purchasys.dto.admin.product.ProductStatsResponse;
import com.example.purchasys.entity.Brands;
import com.example.purchasys.entity.Categories;
import com.example.purchasys.entity.Products;
import com.example.purchasys.mapper.ProductMapper;
import com.example.purchasys.repository.BrandsRepository;
import com.example.purchasys.repository.CategoriesRepository;
import com.example.purchasys.repository.ProductsRepository;
import com.example.purchasys.service.ProductService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@RequiredArgsConstructor
@Transactional
@Slf4j
public class ProductServiceImpl implements ProductService {
    
    private final ProductsRepository productsRepository;
    private final ProductMapper productMapper;
    private final CategoriesRepository categoriesRepository;
    private final BrandsRepository brandsRepository;

    @Override
    @Transactional(readOnly = true)
    public List<ProductResponse> getAllProducts() {
        log.info("Fetching all products");
        return productsRepository.findAll().stream()
        .map(productMapper::toResponse)
        .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public ProductResponse getProductById(Long productId) {
        log.info("Fetching product by id: {}", productId);
        Products product = productsRepository.findById(productId)
        .orElseThrow(() -> new RuntimeException("Product not found with id:" + productId));
        return productMapper.toResponse(product);
    }

    @Override
    public ProductResponse createProduct(ProductRequest request) {
        log.info("Creating product: {}", request.getName());

        Categories category = categoriesRepository.findById(request.getCategoryId())
        .orElseThrow(() -> new RuntimeException("Category not found with id:" + request.getCategoryId()));

        Brands brand = brandsRepository.findById(request.getBrandId())
        .orElseThrow(() -> new RuntimeException("Brand not found with id:" + request.getBrandId()));

        Products product = productMapper.toEntity(request, category, brand);
        Products savedProduct = productsRepository.save(product);

        log.info("Product created successfully with id: {}", savedProduct.getProductId());
        return productMapper.toResponse(savedProduct);
    }

    @Override
    public ProductResponse updateProduct(Long productId, ProductRequest request) {
        log.info("Updating product: {}", productId);

        Products product = productsRepository.findById(productId)
        .orElseThrow(() -> new RuntimeException("Product not found with id:" + productId));

        Categories category = categoriesRepository.findById(request.getCategoryId())
        .orElseThrow(() -> new RuntimeException("Category not found with id:" + request.getCategoryId()));

        Brands brand = brandsRepository.findById(request.getBrandId())
        .orElseThrow(() -> new RuntimeException("Brand not found with id:" + request.getBrandId()));

        productMapper.updateEntity(product, request, category, brand);
        Products updatedProduct = productsRepository.save(product);

        log.info("Product updated successfully with id: {}", updatedProduct.getProductId());
        return productMapper.toResponse(updatedProduct);
    }

    @Override
    public void deleteProduct(Long productId) {
        log.info("Deleting product: {}", productId);
        productsRepository.findById(productId)
        .orElseThrow(() -> new RuntimeException("Product not found with id:" + productId));
        productsRepository.deleteById(productId);
        log.info("Product deleted successfully with id: {}", productId);
    }

    @Override
    public ProductStatsResponse getProductStats() {
        log.info("Getting product stats");
        
        List<Products> allProducts = productsRepository.findAll();
        long totalProducts = allProducts.size();

        long productsInStock = allProducts.stream()
        .filter(product -> product.getStockQuantity() != null && product.getStockQuantity() > 0)
        .count();

        long outOfStockProducts = totalProducts - productsInStock;

        long lowStockProducts = allProducts.stream()
        .filter(product -> product.getStockQuantity() != null && product.getStockQuantity() > 0 && product.getStockQuantity() < 10)
        .count();

        BigDecimal totalValue = allProducts.stream()
        .filter(product -> product.getPrice() != null)
        .map(product -> product.getPrice().multiply(BigDecimal.valueOf(product.getStockQuantity())))
        .reduce(BigDecimal.ZERO, BigDecimal::add);

        NumberFormat formatter = NumberFormat.getCurrencyInstance(new Locale("vi", "VN"));
        String formattedValue = formatter.format(totalValue);

        return ProductStatsResponse.builder()
                .totalProducts(totalProducts)
                .productsInStock(productsInStock)
                .outOfStockProducts(outOfStockProducts)
                .totalInventoryValue(formattedValue)
                .lowStockProducts(lowStockProducts)
                .build();
    }

    @Override
    @Transactional(readOnly = true)
    public List<ProductResponse> getLowStockProducts(Long threshold) {
        log.info("Getting low stock products with threshold: {}", threshold);
        return productsRepository.findAll().stream()
        .filter(product -> product.getStockQuantity() != null && product.getStockQuantity() < threshold && product.getStockQuantity() > 0)
        .map(productMapper::toResponse)
        .collect(Collectors.toList());
    }
}
