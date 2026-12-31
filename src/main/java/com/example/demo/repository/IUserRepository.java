package com.example.demo.repository;

import com.example.demo.entity.User;

import java.util.List;
import java.util.UUID;

public interface IUserRepository {
    List<User> findAll();
    User findById(UUID id);
    User save(User user);
    void deleteById(UUID id);
    boolean existsByUsername(String username);
    boolean existsByEmail(String email);
}
