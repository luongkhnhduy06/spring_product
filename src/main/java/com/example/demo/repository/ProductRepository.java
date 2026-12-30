package com.example.demo.repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.springframework.stereotype.Repository;

import com.example.demo.entity.Product;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

@Repository
public class ProductRepository implements IProductRepository {
    @PersistenceContext
    private EntityManager en;

    @Override
    public List<Product> findAll() {
        return en.createQuery("SELECT p FROM Product p", Product.class).getResultList();
    }

    @Override
    public Optional<Product> findById(UUID id) {
        if (id == null) {
            return Optional.empty();
        }
        Product product = en.find(Product.class, id);
        return Optional.ofNullable(product);
    }

    @Override
    public Product save(Product product) {
        if (product.getId() == null) {
            en.persist(product);
            return product;
        } else {
            return en.merge(product);
        }
    }

    @Override
    public void deleteById(UUID id) {
        Product product = en.find(Product.class, id);
        if (product != null) {
            en.remove(product);
        }
    }

    public boolean existsBySku(String sku) {
        Long count = en.createQuery("SELECT COUNT(p) FROM Product p WHERE p.sku = :sku", Long.class)
                .setParameter("sku", sku)
                .getSingleResult();
        return count > 0;
    }

}
