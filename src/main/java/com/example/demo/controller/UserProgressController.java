package com.example.demo.controller;

import com.example.demo.dto.request.UserProgressRequest;
import com.example.demo.dto.response.UserProgressResponse;
import com.example.demo.entity.User;
import com.example.demo.service.UserProgressService;
import com.example.demo.service.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/progress")
public class UserProgressController {

    @Autowired
    private UserProgressService userProgressService;
    
    @Autowired
    private UserService userService;

    @PostMapping
    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<UserProgressResponse> updateProgress(
            @Valid @RequestBody UserProgressRequest request,
            Authentication authentication
    ) {
        // Get user from authentication
        String username = authentication.getName();
        User user = userService.getUserEntityByUsername(username);
        
        UserProgressResponse response = userProgressService.updateProgress(user.getUserId(), request);
        return ResponseEntity.ok(response);
    }
    
    @GetMapping
    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<List<UserProgressResponse>> getCurrentUserProgress(
            Authentication authentication
    ) {
        // Get user from authentication
        String username = authentication.getName();
        User user = userService.getUserEntityByUsername(username);
        
        List<UserProgressResponse> progress = userProgressService.getUserProgress(user.getUserId());
        return ResponseEntity.ok(progress);
    }

    @GetMapping("/user/{userId}")
    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<List<UserProgressResponse>> getUserProgress(@PathVariable Long userId) {
        List<UserProgressResponse> progress = userProgressService.getUserProgress(userId);
        return ResponseEntity.ok(progress);
    }

    @GetMapping("/user/{userId}/status/{status}")
    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<List<UserProgressResponse>> getUserProgressByStatus(
            @PathVariable Long userId,
            @PathVariable String status
    ) {
        List<UserProgressResponse> progress = userProgressService.getUserProgressByStatus(userId, status);
        return ResponseEntity.ok(progress);
    }
}