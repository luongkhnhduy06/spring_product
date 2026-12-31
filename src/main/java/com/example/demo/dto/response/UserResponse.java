package com.example.demo.dto.response;

import java.time.LocalDateTime;
import java.util.UUID;

public record UserResponse(
    UUID id,
    String username,
    String email,
    String fullname,
    String role,
    Boolean isactive,
    LocalDateTime createdAt,
    LocalDateTime updatedAt
) {
    
}
