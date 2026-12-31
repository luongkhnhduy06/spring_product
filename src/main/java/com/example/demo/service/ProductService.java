package com.example.demo.service;

import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.example.demo.dto.request.ProductRequest;
import com.example.demo.dto.response.ProductResponse;
import com.example.demo.entity.Product;
import com.example.demo.entity.exceptions.AppException;
import com.example.demo.entity.exceptions.ErrorCode;
import com.example.demo.mapper.IProductMapper;
import com.example.demo.repository.IProductRepository;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class ProductService implements IProductService {
    private final IProductRepository productRepository;
    private final IProductMapper productMapper;

    @Override
    public List<ProductResponse> getAllProducts() {
        return productRepository.findAll()
                .stream()
                .map(productMapper::toProductResponse)
                .toList();
    }

    @Override
    public ProductResponse getProductById(UUID id) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new AppException(ErrorCode.PRODUCT_NOT_FOUND));
        return productMapper.toProductResponse(product);
    }

    @Override
    @Transactional
    public ProductResponse createProduct(ProductRequest request) {
        if (productRepository.existsBySku(request.sku())) {
            throw new AppException(ErrorCode.DUPLICATE_PRODUCT_SKU);
        }

        String status = (request.stockQuantity() != null && request.stockQuantity() > 0)
                ? "ACTIVE"
                : "OUT_OF_STOCK";

        Product product = productMapper.toEntity(request);
        product.setStatus(status);

        Product saved = productRepository.save(product);
        return productMapper.toProductResponse(saved);
    }

    @Override
    @Transactional
    public ProductResponse updateProduct(UUID id, ProductRequest request) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new AppException(ErrorCode.PRODUCT_NOT_FOUND));

        if (!product.getSku().equals(request.sku()) && productRepository.existsBySku(request.sku())) {
            throw new AppException(ErrorCode.DUPLICATE_PRODUCT_SKU);
        }

        product.setSku(request.sku());
        product.setName(request.name());
        product.setDescription(request.description());
        product.setPrice(request.price());
        product.setStockQuantity(request.stockQuantity());
        product.setImageUrl(request.imageUrl());
        product.setStatus(request.stockQuantity() > 0 ? "ACTIVE" : "OUT_OF_STOCK");

        Product updated = productRepository.save(product);
        return productMapper.toProductResponse(updated);
    }

    @Override
    @Transactional
    public void deleteProduct(UUID id) {
        if (productRepository.findById(id).isEmpty()) {
            throw new AppException(ErrorCode.PRODUCT_NOT_FOUND);
        }
        productRepository.deleteById(id);
    }
}
