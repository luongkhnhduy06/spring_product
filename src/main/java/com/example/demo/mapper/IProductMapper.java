package com.example.demo.mapper;

import com.example.demo.dto.request.ProductRequest;
import com.example.demo.dto.response.ProductResponse;
import com.example.demo.entity.Product;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface IProductMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(source = "productRequest.sku", target = "sku")
    @Mapping(source = "productRequest.name", target = "name")
    @Mapping(source = "productRequest.description", target = "description")
    @Mapping(source = "productRequest.price", target = "price")
    @Mapping(source = "productRequest.stockQuantity", target = "stockQuantity")
    @Mapping(source = "productRequest.imageUrl", target = "imageUrl")
    @Mapping(source = "productRequest.status", target = "status")
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    Product toEntity(ProductRequest productRequest);

    @Mapping(source = "product.id", target = "id")
    @Mapping(source = "product.sku", target = "sku")
    @Mapping(source = "product.name", target = "name")
    @Mapping(source = "product.description", target = "description")
    @Mapping(source = "product.price", target = "price")
    @Mapping(source = "product.stockQuantity", target = "stockQuantity")
    @Mapping(source = "product.imageUrl", target = "imageUrl")
    @Mapping(source = "product.status", target = "status")
    @Mapping(source = "product.createdAt", target = "createdAt")
    @Mapping(source = "product.updatedAt", target = "updatedAt")
    ProductResponse toProductResponse(Product product);
}