package com.example.fitnesstracker.service;

import com.example.fitnesstracker.dto.UserRegistrationDto;
import com.example.fitnesstracker.model.User;
import com.example.fitnesstracker.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public User register(UserRegistrationDto dto) {
        User user = new User(dto.getUsername(),
                passwordEncoder.encode(dto.getPassword()),
                dto.getWeight(), dto.getHeight(), dto.getAge(), dto.getGoal());
        return userRepository.save(user);
    }

    @Override
    public Optional<User> findByUsername(String username) {
        return userRepository.findByUsername(username);
    }
}