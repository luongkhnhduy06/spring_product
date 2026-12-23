package com.example.demo.repository;

import com.example.demo.entity.Warehouse;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class WarehouseRepository implements IWarehouseRepository {

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public Warehouse createWarehouse(Warehouse warehouse) {
        entityManager.persist(warehouse);
        return warehouse;
    }

    @Override
    public Warehouse updateWarehouse(Long id, Warehouse warehouse) {
        Warehouse existingWarehouse = entityManager.find(Warehouse.class, id);
        if (existingWarehouse != null) {
            existingWarehouse.setName(warehouse.getName());
            existingWarehouse.setCode(warehouse.getCode());
            existingWarehouse.setDescription(warehouse.getDescription());
            existingWarehouse.setAddress(warehouse.getAddress());
            existingWarehouse.setManager(warehouse.getManager());
            existingWarehouse.setIsActive(warehouse.getIsActive());
            entityManager.merge(existingWarehouse);
        }
        return existingWarehouse;
    }

    @Override
    public Warehouse getWarehouseById(Long id) {
        return entityManager.find(Warehouse.class, id);
    }

    @Override
    public List<Warehouse> getAllWarehouses() {
        return entityManager.createQuery("SELECT w FROM Warehouse w", Warehouse.class).getResultList();
    }

    @Override
    public void deleteWarehouse(Long id) {
        Warehouse warehouse = entityManager.find(Warehouse.class, id);
        if (warehouse != null) {
            entityManager.remove(warehouse);
        }
    }
}
