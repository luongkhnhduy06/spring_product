package com.example.demo.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "warehouses")
@Builder
public class warehouse {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", nullable = false, updatable = false)
    private UUID id;
    @Column(name = "name", nullable = false, unique = true, length = 50)
    private String name;
    
    @Column(name = "code", length = 20, nullable = false, unique = true)
    private String code;
    
    @Column(name = "description", length = 200)
    private String description;
    
    @Column(name = "address", length = 200)
    private String address;
    
    @Column(name = "manager_name", length = 100)
    private String managerName;
    
    @Column(name = "phone", length = 20)
    private String phone;
    
    
    @Column(name = "email", length = 100)
    private String email;
    
    @Builder.Default
    @Column(name = "is_active", nullable = false)
    private Boolean isactive = true;
    
    @Column(name = "created_at", nullable = false)
    private LocalDateTime createdAt;
    
    @Column(name = "updated_at", nullable = false)
    private LocalDateTime updatedAt;
    
}
