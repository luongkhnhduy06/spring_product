package com.example.demo.service;

import com.example.demo.dto.request.UserRequest;
import com.example.demo.dto.response.UserResponse;
import com.example.demo.entity.User;
import com.example.demo.repository.IUserRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class UserService implements IUserService {

    private final IUserRepository userRepository;

    @Override
    public List<UserResponse> getAllUsers() {
        return userRepository.findAll()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    @Override
    public UserResponse getUserById(UUID id) {
        User user = userRepository.findById(id);
        if (user == null) {
            throw new IllegalArgumentException("Không tìm thấy người dùng với id: " + id);
        }
        return toResponse(user);
    }

    @Transactional
    @Override
    public UserResponse createUser(UserRequest request) {
        if (userRepository.existsByUsername(request.username())) {
            throw new IllegalArgumentException("Username đã tồn tại: " + request.username());
        }
        if (userRepository.existsByEmail(request.email())) {
            throw new IllegalArgumentException("Email đã tồn tại: " + request.email());
        }

        User user = User.builder()
                .username(request.username())
                .email(request.email())
                .password("123456")
                .fullname(request.fullname())
                .role(request.role())
                .isactive(request.isactive())
                .build();

        return toResponse(userRepository.save(user));
    }

    @Transactional
    @Override
    public UserResponse updateUser(UUID id, UserRequest request) {
        User user = userRepository.findById(id);
        if (user == null) {
            throw new IllegalArgumentException("Không tìm thấy người dùng với id: " + id);
        }
        if (!user.getUsername().equals(request.username()) && userRepository.existsByUsername(request.username())) {
            throw new IllegalArgumentException("Username đã tồn tại: " + request.username());
        }
        if (!user.getEmail().equals(request.email()) && userRepository.existsByEmail(request.email())) {
            throw new IllegalArgumentException("Email đã tồn tại: " + request.email());
        }

        user.setUsername(request.username());
        user.setEmail(request.email());
        user.setFullname(request.fullname());
        user.setRole(request.role());
        user.setIsactive(request.isactive());

        return toResponse(userRepository.save(user));
    }

    @Transactional
    @Override
    public void deleteUser(UUID id) {
        User user = userRepository.findById(id);
        if (user == null) {
            throw new IllegalArgumentException("Không tìm thấy người dùng với id: " + id);
        }
        userRepository.deleteById(id);
    }

    private UserResponse toResponse(User user) {
        return new UserResponse(
                user.getId(),
                user.getUsername(),
                user.getEmail(),
                user.getFullname(),
                user.getRole(),
                user.getIsactive(),
                user.getCreatedAt(),
                user.getUpdatedAt());
    }
}
