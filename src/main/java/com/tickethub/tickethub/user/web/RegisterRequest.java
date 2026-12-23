package com.tickethub.tickethub.user.web;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record RegisterRequest(
        @NotBlank(message = "Email không được để trống") @Email(message = "Email không hợp lệ") @Size(max = 255) String email,

        @NotBlank(message = "Mật khẩu không được để trống") @Size(min = 8, max = 72, message = "Mật khẩu phải từ 8 đến 72 ký tự") String password,

        @NotBlank(message = "Họ tên không được để trống") @Size(max = 255) String fullName) {
}