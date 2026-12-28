package com.example.demo.dto.request;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record InvoiceRequest(
   @NotBlank(message = "Tên khách hàng không được để trống")
   String customerName,
  @NotNull(message = "Email khách hàng không được để trống")
  @Min(value = 1, message = "Số lượng phải lớn hơn 0")
   Integer quantity,
   @NotNull(message = "Tổng số tiền không được để trống")
   java.math.BigDecimal totalAmount,
   @NotBlank(message = "Trạng thái không được để trống")
   String status
) {
    
}
