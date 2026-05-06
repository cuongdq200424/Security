package com.example.springsecurity_demo.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.Set;

@Getter
@AllArgsConstructor
public class UserResponse {
    private String username;
    private Set<String> roles;
}
