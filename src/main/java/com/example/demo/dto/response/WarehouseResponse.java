package com.example.demo.dto.response;

public record WarehouseResponse(
        Long id,
        String name,
        String code,
        String description,
        String address,
        String manager,
        Boolean isActive
) {
}
