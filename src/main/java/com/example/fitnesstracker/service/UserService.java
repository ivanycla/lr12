package com.example.fitnesstracker.service;

import com.example.fitnesstracker.dto.UserRegistrationDto;
import com.example.fitnesstracker.model.User;
import java.util.Optional;

public interface UserService {
    User register(UserRegistrationDto dto);
    Optional<User> findByUsername(String username);
}