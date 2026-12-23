package com.example.demo.repository;


import com.example.demo.entity.Warehouse;

import java.util.List;

public interface IWarehouseRepository {
    public Warehouse createWarehouse(Warehouse warehouse);
    public Warehouse updateWarehouse(Long id, Warehouse warehouse);
    public Warehouse getWarehouseById(Long id);
    public List<Warehouse> getAllWarehouses();
    public void deleteWarehouse(Long id);
}
