package com.example.demo.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;

public record WarehouseRequest(
        @Schema(description = "The name of the warehouse", example = "Warehouse A", defaultValue = "Warehouse A")
        String name,
        @Schema(description = "The code of the warehouse", example = "WH-A", defaultValue = "WH-A")
        String code,
        @Schema(description = "The description of the warehouse", example = "This is Warehouse A", defaultValue = "This is Warehouse A")
        String description,
        @Schema(description = "The address of the warehouse", example = "123 Main St, City, Country", defaultValue = "123 Main St, City, Country")
        String address,
        @Schema(description = "The manager of the warehouse", example = "John Doe", defaultValue = "John Doe")
        String manager,
        @Schema(description = "Indicates if the warehouse is active", example = "true", defaultValue = "true")
        Boolean isActive
) {
}
