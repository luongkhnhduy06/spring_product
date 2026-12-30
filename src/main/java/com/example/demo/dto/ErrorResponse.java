package com.example.demo.dto;

import java.time.Instant;

public record ErrorResponse(
    Instant timestamp,
    int status,
    int code,
    String errorCode,
    String message,
    Object details,
    String path    
){}