package com.example.demo.service;

import java.util.List;
import java.util.UUID;
import com.example.demo.dto.request.ProductRequest;
import com.example.demo.dto.response.ProductResponse;

public interface IProductService {
    List<ProductResponse> getAllProducts();
    ProductResponse getProductById(UUID id);
    ProductResponse createProduct(ProductRequest productRequest);
    ProductResponse updateProduct(UUID id, ProductRequest productRequest);
    void deleteProduct(UUID id);
}
