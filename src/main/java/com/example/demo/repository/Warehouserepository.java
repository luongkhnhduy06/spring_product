package com.example.demo.repository;

import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Repository;

import com.example.demo.entity.warehouse;

import jakarta.persistence.PersistenceContext;
@Repository
public class Warehouserepository implements IWarehouseRepository {
    @PersistenceContext
    private jakarta.persistence.EntityManager en;
    @Override
    public List<warehouse> findAll() {
        return en.createQuery("SELECT w FROM warehouse w", warehouse.class).getResultList();
    }

    @Override
    public warehouse findById(UUID id) {
        return en.find(warehouse.class, id);
    }

    @Override
    public warehouse save(warehouse warehouse) {
        en.persist(warehouse);
        return warehouse;
    }

    @Override
    public void deleteById(UUID id) {
        warehouse warehouse = findById(id);
        if (warehouse != null) {
            en.remove(warehouse);
        }
    }

    @Override
    public boolean existsById(UUID id) {
        return findById(id) != null;
    }

    @Override
    public boolean existsByCode(String code) {
        Long count = en.createQuery("SELECT COUNT(w) FROM warehouse w WHERE w.code = :code", Long.class)
                .setParameter("code", code)
                .getSingleResult();
        return count > 0;
    }

    @Override
    public boolean existsByName(String name) {
        Long count = en.createQuery("SELECT COUNT(w) FROM warehouse w WHERE w.name = :name", Long.class)
                .setParameter("name", name)
                .getSingleResult();
        return count > 0;
    }

    }
    

