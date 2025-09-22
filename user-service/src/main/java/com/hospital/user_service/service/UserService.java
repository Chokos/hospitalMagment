package com.hospital.user_service.service;

import com.hospital.user_service.dto.UserRequest;
import com.hospital.user_service.model.User;
import com.hospital.user_service.repository.UserRepository;

import java.util.Optional;

public class UserService {

    private final UserRepository userRepository;
    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }
    public User createUser(UserRequest dto) {
        //checking email
        if(userRepository.findByEmail(dto.email()).isPresent()){
            throw new IllegalArgumentException("Email already exists");
        }
        User user = User.builder()
                .name(dto.name())
                .password(dto.password()) // later hash it
                .email(dto.email())
                .phone(dto.phone())
                .address(dto.address())
                .role(dto.role())
                .build();

        return userRepository.save(user);
    }
    public Optional<User> getUserById(Long id) {
        return userRepository.findById(id);
    }

    public Optional<User> getUserByEmail(String email) {
        return userRepository.findByEmail(email);
    }
}
