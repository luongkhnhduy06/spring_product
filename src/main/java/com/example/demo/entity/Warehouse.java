package com.example.demo.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.SuperBuilder;

import com.example.demo.entity.commons.BaseEntity;

@Entity
@Table(name = "warehouses")
@Getter
@Setter
@NoArgsConstructor
@SuperBuilder
public class Warehouse extends BaseEntity {
    // warehouse entity
    @Column(nullable = false)
    private String name;
    @Column(unique = true)
    private String code;
    @Column(columnDefinition = "TEXT")
    private String description;
    @Column(columnDefinition = "TEXT")
    private String address;
    @Column(nullable = false)
    private String manager;
}
