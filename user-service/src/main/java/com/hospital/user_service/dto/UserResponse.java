package com.hospital.user_service.dto;

import com.hospital.user_service.model.Role;

public record UserResponse(
        Long id,
        String name,
        String email,
        String phone,
        String address,
        Role role,
        boolean active
) {}
