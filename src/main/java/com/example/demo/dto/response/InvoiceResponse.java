package com.example.demo.dto.response;

import java.math.BigDecimal;

public record InvoiceResponse(
     String customerName,
     Integer quantity,
     BigDecimal totalAmount,
     String status
) {
    
}
