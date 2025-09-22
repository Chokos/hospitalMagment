package com.hospital.user_service.dto;

import com.hospital.user_service.model.Role;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record UserRequest(
        @NotBlank(message = "Name is required")
        String name,

        @NotBlank(message = "Password is required")
        String password,

        @Email(message = "Email must be valid")
        @NotBlank(message = "Email is required")
        String email,

        String phone,
        String address,

        Role role
) {}

