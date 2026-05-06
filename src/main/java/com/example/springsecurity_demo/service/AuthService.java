package com.example.springsecurity_demo.service;

import com.example.springsecurity_demo.dto.RegisterRequest;
import com.example.springsecurity_demo.entity.Role;
import com.example.springsecurity_demo.entity.User;
import com.example.springsecurity_demo.repository.RoleRepository;
import com.example.springsecurity_demo.repository.UserRepository;
import com.example.springsecurity_demo.security.CustomUserDetails;
import com.example.springsecurity_demo.util.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;
    private final AuthenticationManager authManager;

    public String login(String username, String password) {
        authManager.authenticate(
                new UsernamePasswordAuthenticationToken(username, password)
        );

        User user = userRepository.findByUsername(username).get();
        return jwtUtil.generateToken(new CustomUserDetails(user));
    }

    public void register(RegisterRequest request) {
        User user = new User();
        user.setUsername(request.getUsername());
        user.setPassword(passwordEncoder.encode(request.getPassword()));

        Role role = roleRepository.findByName("ROLE_USER").get();
        user.getRoles().add(role);

        userRepository.save(user);
    }
}
