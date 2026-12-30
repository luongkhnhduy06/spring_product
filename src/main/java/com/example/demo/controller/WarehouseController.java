package com.example.demo.controller;

import com.example.demo.dto.request.WarehouseRequest;
import com.example.demo.dto.response.WarehouseResponse;
import com.example.demo.service.IWarehouseService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/warehouses")
@AllArgsConstructor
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
    // Create Warehouse 
    @PostMapping
    public WarehouseResponse createWarehouse(@RequestBody @Valid WarehouseRequest warehouseRequest) {
        return warehouseService.createWarehouse(warehouseRequest);
    }

    // Update Warehouse
    @PutMapping("/{id}")
    public WarehouseResponse updateWarehouse(@PathVariable UUID id, @Valid @RequestBody WarehouseRequest warehouseRequest) {
        return warehouseService.updateWarehouse(id, warehouseRequest);
    }

    @DeleteMapping("/{id}")
    public void deleteWarehouse(@PathVariable UUID id) {
        warehouseService.deleteWarehouse(id);
    }
}
