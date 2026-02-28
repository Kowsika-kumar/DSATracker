package com.example.demo.controller;

import com.example.demo.dto.request.UserProgressRequest;
import com.example.demo.dto.response.UserProgressResponse;
import com.example.demo.service.UserProgressService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/progress")
@CrossOrigin(origins = "*")
public class UserProgressController {

    @Autowired
    private UserProgressService userProgressService;

    @PostMapping
    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<UserProgressResponse> updateProgress(
            @Valid @RequestBody UserProgressRequest request,
            Authentication authentication
    ) {
        // Get user ID from authentication (you'll need to implement this)
        Long userId = 1L; // TODO: Extract from JWT token
        UserProgressResponse response = userProgressService.updateProgress(userId, request);
        return ResponseEntity.ok(response);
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