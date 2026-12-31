package com.example.demo.repository;

import com.example.demo.entity.User;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import lombok.RequiredArgsConstructor;

import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Repository;

@Repository
@RequiredArgsConstructor
public class UserRepository implements IUserRepository {
    private final EntityManager en;
    @PersistenceContext
    @Override
    public List<User> findAll() {
        if (en != null) {
            return en.createQuery("SELECT u FROM User u", User.class).getResultList();
        }
        return List.of();
    }

    @Override
    public User findById(UUID id) {
        if (en != null) {
            return en.find(User.class, id);
        }
        return null;
    }

    @Override
    public User save(User user) {
        if (en != null && user != null) {
            if (user.getId() == null) {
                en.persist(user);
                return user;
            }
            return en.merge(user);
        }
        return null;
    }

    @Override
    public void deleteById(UUID id) {
        if (en != null) {
            User user = en.find(User.class, id);
            if (user != null) {
                en.remove(user);
            }
        }
    }

    @Override
    public boolean existsByUsername(String username) {
        Long count = en.createQuery("SELECT COUNT(u) FROM User u WHERE u.username = :username", Long.class)
                .setParameter("username", username)
                .getSingleResult();
        return count > 0;
    }

    @Override
    public boolean existsByEmail(String email) {
        Long count = en.createQuery("SELECT COUNT(u) FROM User u WHERE u.email = :email", Long.class)
                .setParameter("email", email)
                .getSingleResult();
        return count > 0;
    }
}
