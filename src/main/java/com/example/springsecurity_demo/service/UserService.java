package com.example.springsecurity_demo.service;

import com.example.springsecurity_demo.dto.UserResponse;
import com.example.springsecurity_demo.entity.Role;
import com.example.springsecurity_demo.entity.User;
import com.example.springsecurity_demo.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Set;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    public UserResponse getCurrentUser(String username) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Set<String> roles = user.getRoles()
                .stream()
                .map(Role::getName)
                .collect(Collectors.toSet());

        return new UserResponse(user.getUsername(), roles);
    }
}
