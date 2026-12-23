package com.example.demo.service;

import java.util.List;
import java.util.UUID;

import com.example.demo.dto.request.WarehouseRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import com.example.demo.dto.response.WarehouseResponse;
import com.example.demo.repository.IWarehouseRepository;

import org.springframework.transaction.annotation.Transactional;



@Service
@RequiredArgsConstructor
public class WarehouseService implements IWarehouseService {
    private final IWarehouseRepository warehouseRepository;
    
     @Transactional
     @Override 
         public List<WarehouseResponse> getAllWarehouses() {
        return warehouseRepository.findAll()
                .stream()
                .map(warehouse -> new WarehouseResponse(
                        warehouse.getName(),
                        warehouse.getCode(),
                        warehouse.getDescription(),
                        warehouse.getAddress(),
                        warehouse.getManagerName(),
                        warehouse.getPhone(),
                        warehouse.getEmail()
                ))
                .toList();
    }
   
    
    @Transactional
    @Override
    public WarehouseResponse getWarehouseById(UUID id) {
        com.example.demo.entity.warehouse warehouse = warehouseRepository.findById(id);
        if (warehouse == null) {
            throw new IllegalArgumentException("Không tìm thấy kho với id: " + id);
        }
        return toResponse(warehouse);
       
    }
    @Transactional
    @Override
    public WarehouseResponse createWarehouse(WarehouseRequest request) {
        if (warehouseRepository.existsByCode(request.code())) {
            throw new IllegalArgumentException("Mã kho đã tồn tại: " + request.code());
        }

        com.example.demo.entity.warehouse warehouse = com.example.demo.entity.warehouse.builder()
                .name(request.name())
                .code(request.code())
                .description(request.description())
                .address(request.address())
                .managerName(request.managerName())
                .phone(request.phone())
                .email(request.email())
                .build();

        com.example.demo.entity.warehouse saved = warehouseRepository.save(warehouse);
        return toResponse(saved);
    }

    @Transactional
    @Override
    public WarehouseResponse updateWarehouse(UUID id, WarehouseRequest request) {
       if (!warehouseRepository.existsById(id)) {
            throw new IllegalArgumentException("Không tìm thấy kho với id: " + id);
        }


        com.example.demo.entity.warehouse warehouse = com.example.demo.entity.warehouse.builder()
                .id(id)
                .name(request.name())
                .code(request.code())
                .description(request.description())
                .address(request.address())
                .managerName(request.managerName())
                .phone(request.phone())
                .email(request.email())
                .build();

        com.example.demo.entity.warehouse updated = warehouseRepository.save(warehouse);
        return toResponse(updated);
    }
    @Transactional
    @Override
    public void deleteWarehouse(UUID id) {
        if (!warehouseRepository.existsById(id)) {
            throw new IllegalArgumentException("Không tìm thấy kho với id: " + id);
        }
        warehouseRepository.deleteById(id);
    }
    
    @Override
    public boolean existsById(UUID id) {
        return warehouseRepository.existsById(id);
    }

    @Override
    public boolean existsByCode(String code) {
        return warehouseRepository.existsByCode(code);
    }

    private WarehouseResponse toResponse(com.example.demo.entity.warehouse warehouse) {
        return new WarehouseResponse(
                warehouse.getName(),
                warehouse.getCode(),
                warehouse.getDescription(),
                warehouse.getAddress(),
                warehouse.getManagerName(),
                warehouse.getPhone(),
                warehouse.getEmail()
        );
    }
    }
    

