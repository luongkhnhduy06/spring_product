package com.example.demo.dto.response;

public record WarehouseResponse(
    String name,
    String code,
    String description,
    String address,
    String managerName,
    String phone,
    String email
) {
}