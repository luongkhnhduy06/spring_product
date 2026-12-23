package com.example.demo.repository;

import java.util.List;
import java.util.UUID;

import com.example.demo.entity.warehouse;
public interface IWarehouseRepository {
    List<warehouse> findAll();
    warehouse findById(UUID id);
    warehouse save(warehouse warehouse);
    void deleteById(UUID id);
    boolean existsById(UUID id);
    boolean existsByCode(String code);
    boolean existsByName(String name);
}
                