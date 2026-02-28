package com.example.demo.mapper;

import com.example.demo.dto.response.UserResponse;
import com.example.demo.entity.User;

import java.util.ArrayList;
import java.util.stream.Collectors;

public class UserMapper {

    public static UserResponse toResponse(User user) {
        UserResponse response = new UserResponse();
        response.setId(user.getUserId());
        response.setUsername(user.getUsername());
        response.setEmail(user.getEmail());
        response.setCreatedAt(user.getCreatedAt());
        
        // Handle roles carefully
        if (user.getRoles() != null && !user.getRoles().isEmpty()) {
            response.setRoles(user.getRoles().stream()
                    .map(role -> role.getRoleName().name())
                    .collect(Collectors.toList()));
        } else {
            response.setRoles(new ArrayList<>());
        }
        
        return response;
    }
}
