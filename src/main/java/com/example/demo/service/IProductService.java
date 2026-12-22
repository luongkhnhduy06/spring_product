package com.example.demo.service;

import java.util.List;

import com.example.demo.dto.request.ProductRequest;
import com.example.demo.dto.response.ProductResponse;

public interface IProductService {
    List<ProductResponse> getAllProducts();
    ProductResponse getProductById(Long id);
    ProductResponse createProduct(ProductRequest productRequest);
    ProductResponse updateProduct(Long id, ProductRequest productRequest);
    void deleteProduct(Long id);
}
