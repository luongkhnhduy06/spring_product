// invoice entity
package com.example.demo.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;
import java.util.UUID;


@Entity
@Table(name = "invoices")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Invoice {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private UUID id;
    @Column(nullable = false, unique = true)
    private String invoiceNumber;
    @Column(nullable = false, columnDefinition = "TIMESTAMP")
    private Instant invoiceDate=Instant.now();
    @Column(nullable = false)
    private Double totalAmount;
    @Column(nullable = false)
    private String status;
    @Column(nullable = false)
    private String customerName;
    private String customerEmail;
    @Column(nullable = false)
    private String customerPhone;
    @Column(nullable = false)
    private String customerAddress;
    @ManyToOne
    @JoinColumn(name = "warehouse_id")
    private Warehouse warehouse;
}
