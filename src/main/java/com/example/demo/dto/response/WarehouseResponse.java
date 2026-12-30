package com.example.demo.dto.response;

import java.util.UUID;

public record WarehouseResponse(
        UUID id,
        String name,
        String code,
        String description,
        String address,
        String manager,
        Boolean isActive
) {
}
