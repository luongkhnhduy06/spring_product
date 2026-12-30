package com.example.demo.repository;

import com.example.demo.entity.Warehouse;

import java.util.List;
import java.util.UUID;

public interface IWarehouseRepository {
    public Warehouse createWarehouse(Warehouse warehouse);

    public Warehouse updateWarehouse(UUID id, Warehouse warehouse);

    public Warehouse getWarehouseById(UUID id);

    public List<Warehouse> getAllWarehouses();

    public void deleteWarehouse(UUID id);
}
