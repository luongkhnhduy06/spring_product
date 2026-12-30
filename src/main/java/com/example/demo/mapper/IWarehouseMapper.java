package com.example.demo.mapper;

import com.example.demo.dto.request.WarehouseRequest;
import com.example.demo.dto.response.WarehouseResponse;
import com.example.demo.entity.Warehouse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface IWarehouseMapper {

    @Mapping(source = "warehouseRequest.name", target = "name")
    @Mapping(source = "warehouseRequest.code", target = "code")
    @Mapping(source = "warehouseRequest.description", target = "description")
    @Mapping(source = "warehouseRequest.address", target = "address")
    @Mapping(source = "warehouseRequest.manager", target = "manager")
    @Mapping(source = "warehouseRequest.isActive", target = "isActive", defaultValue = "true")
    Warehouse toEntity(WarehouseRequest warehouseRequest);

    @Mapping(source = "warehouse.name", target = "name")
    @Mapping(source = "warehouse.code", target = "code")
    @Mapping(source = "warehouse.description", target = "description")
    @Mapping(source = "warehouse.address", target = "address")
    @Mapping(source = "warehouse.manager", target = "manager")
    @Mapping(source = "warehouse.active", target = "isActive")
    WarehouseResponse toResponse(Warehouse warehouse);
}
