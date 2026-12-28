package com.example.demo.repository;

import com.example.demo.entity.Invoice;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Repository;
@Repository
public class InvoiceRepository implements IInvoiceRepository {
    @PersistenceContext
    private EntityManager en;


    @Override
    public List<Invoice> findAll() {
        if (en != null) {
            return en.createQuery("SELECT i FROM Invoice i", Invoice.class).getResultList();
        }
        return List.of();
    }
    

    @Override
    public Invoice findById(UUID id) {
        if (id == null || en == null) {
            return null;
        }
        return en.find(Invoice.class, id);
    }

    @Override
    public Invoice save(Invoice invoice) {
        if (en != null && invoice != null) {
            en.persist(invoice);
            return invoice;
        }
        return null;
    }

    @Override
    public void deleteById(UUID id) {
        if (id != null && en != null) {
            Invoice invoice = en.find(Invoice.class, id);
            if (invoice != null) {
                en.remove(invoice);
            }
        }
    }

}