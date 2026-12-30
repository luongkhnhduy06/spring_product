package com.example.demo.service;

import com.example.demo.dto.request.WarehouseRequest;
import com.example.demo.dto.response.WarehouseResponse;
import com.example.demo.entity.Warehouse;
import com.example.demo.mapper.IWarehouseMapper;
import com.example.demo.repository.IWarehouseRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@AllArgsConstructor
public class WarehouseService implements IWarehouseService {

    private final IWarehouseRepository warehouseRepository;
    private final IWarehouseMapper warehouseMapper;

    @Override
    @Transactional
    public WarehouseResponse createWarehouse(WarehouseRequest warehouseRequest) {
        Warehouse result= warehouseRepository.createWarehouse(warehouseMapper.toEntity(warehouseRequest));
        return warehouseMapper.toResponse(result);
    }

    @Override
    @Transactional
    public WarehouseResponse updateWarehouse(UUID id, WarehouseRequest warehouseRequest) {
        Warehouse result= warehouseRepository.updateWarehouse(id, warehouseMapper.toEntity(warehouseRequest));
        return warehouseMapper.toResponse(result);
    }

    @Override
    @Transactional(readOnly = true)
    public WarehouseResponse getWarehouseById(UUID id) {
        Warehouse result= warehouseRepository.getWarehouseById(id);
        return warehouseMapper.toResponse(result);
    }

    @Override
    @Transactional(readOnly = true)
    public List<WarehouseResponse> getAllWarehouses() {
        List<Warehouse> result= warehouseRepository.getAllWarehouses();
        return result.stream().map(warehouseMapper::toResponse).toList();
    }

    @Override
    @Transactional
    public void deleteWarehouse(UUID id) {
        warehouseRepository.deleteWarehouse(id);
    }
}

