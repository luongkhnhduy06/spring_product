package com.example.demo.controller;

import com.example.demo.dto.request.WarehouseRequest;
import com.example.demo.dto.response.WarehouseResponse;
import com.example.demo.service.IWarehouseService;

import java.util.List;
import java.util.UUID;

import org.springframework.web.bind.annotation.*;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/warehouses")
@RequiredArgsConstructor
public class WarehouseController {
    private final IWarehouseService warehouseService;

    @GetMapping
    public List<WarehouseResponse> getAllWarehouses() {
        return warehouseService.getAllWarehouses();
    }

    @GetMapping("/{id}")
    public WarehouseResponse getWarehouseById(@PathVariable UUID id) {
        return warehouseService.getWarehouseById(id);
    }

    @PostMapping
    public WarehouseResponse createWarehouse(@RequestBody WarehouseRequest request) {
        return warehouseService.createWarehouse(request);
    }

    @PutMapping("/{id}")
    public WarehouseResponse updateWarehouse(@PathVariable UUID id, @RequestBody WarehouseRequest request) {
        return warehouseService.updateWarehouse(id, request);
    }

    @DeleteMapping("/{id}")
    public void deleteWarehouse(@PathVariable UUID id) {
        warehouseService.deleteWarehouse(id);
    }
}
