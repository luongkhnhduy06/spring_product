package com.example.demo.service;

import com.example.demo.dto.request.WarehouseRequest;
import com.example.demo.dto.response.WarehouseResponse;

import java.util.List;

public interface IWarehouseService {
    public WarehouseResponse createWarehouse(WarehouseRequest warehouseRequest);
    public WarehouseResponse updateWarehouse(Long id, WarehouseRequest warehouseRequest);
    public WarehouseResponse getWarehouseById(Long id);
    public List<WarehouseResponse> getAllWarehouses();
    public void deleteWarehouse(Long id);
}
