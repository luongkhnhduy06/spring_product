package com.example.demo.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record WarehouseRequest(
        @NotBlank(message = "Tên kho không được để trống")
        @Size(max = 50, message = "Tên kho tối đa 50 ký tự")
        String name,

        @NotBlank(message = "Mã kho không được để trống")
        @Size(max = 20, message = "Mã kho tối đa 20 ký tự")
        String code,

        @Size(max = 200, message = "Mô tả kho tối đa 200 ký tự")
        String description,

        @Size(max = 200, message = "Địa chỉ kho tối đa 200 ký tự")
        String address,

        @Size(max = 100, message = "Tên quản lý kho tối đa 100 ký tự")
        String managerName,

        @Size(max = 20, message = "Số điện thoại quản lý kho tối đa 20 ký tự")
        String phone,

        @Email(message = "Email quản lý kho không hợp lệ")
        @Size(max = 100, message = "Email quản lý kho tối đa 100 ký tự")
        String email,

        Boolean isActive
) {
    public WarehouseRequest {
        if (isActive == null) {
            isActive = true;
        }
    }
}