package com.example.demo.service;

import com.example.demo.dto.request.WarehouseRequest;
import com.example.demo.dto.response.WarehouseResponse;

import java.util.List;
import java.util.UUID;  

public interface IWarehouseService {
    public WarehouseResponse createWarehouse(WarehouseRequest warehouseRequest);
    public WarehouseResponse updateWarehouse(UUID id, WarehouseRequest warehouseRequest);
    public WarehouseResponse getWarehouseById(UUID id);
    public List<WarehouseResponse> getAllWarehouses();
    public void deleteWarehouse(UUID id);
}
