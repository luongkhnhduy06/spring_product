package com.example.demo.repository;

import com.example.demo.entity.Invoice;

import java.util.List;
import java.util.UUID;

public interface IInvoiceRepository {
    List<Invoice> findAll();
    Invoice findById(UUID id);
    Invoice save(Invoice invoice);
    void deleteById(UUID id);
}
