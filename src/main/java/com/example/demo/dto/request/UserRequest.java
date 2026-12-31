package com.example.demo.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record UserRequest(
    @NotBlank(message = "Tên người dùng không được để trống")
    @Size(min = 3, max = 50, message = "Tên người dùng phải có độ dài từ 3 đến 50 ký tự")
    String username,
    @NotBlank(message = "Email không được để trống")
    @Size(min = 3, max = 100, message = "Email phải có độ dài từ 3 đến 100 ký tự")
    @Email(message = "Email không hợp lệ")
    String email,
    @NotBlank(message = "Họ và tên không được để trống")
    @Size(min = 3, max = 100, message = "Họ và tên phải có độ dài từ 3 đến 100 ký tự")
    String fullname,
    @NotBlank(message = "Vai trò không được để trống")
    @Size(min = 3, max = 50, message = "Vai trò phải có độ dài từ 3 đến 50 ký tự")
    String role,
    @NotNull(message = "Trạng thái hoạt động không được để trống")
    Boolean isactive
) {
}
