package com.example.demo.service;

import java.util.List;
import java.util.UUID;

import com.example.demo.dto.request.WarehouseRequest;
import com.example.demo.dto.response.WarehouseResponse;

public interface IWarehouseService {
    List<WarehouseResponse> getAllWarehouses();
    WarehouseResponse getWarehouseById(UUID id);
    WarehouseResponse createWarehouse(WarehouseRequest request);
    WarehouseResponse updateWarehouse(UUID id, WarehouseRequest request);
    void deleteWarehouse(UUID id);
    boolean existsById(UUID id);
    boolean existsByCode(String code);

}
