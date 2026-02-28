package com.example.demo.controller;

import com.example.demo.dto.request.DiscussionRequest;
import com.example.demo.dto.response.DiscussionResponse;
import com.example.demo.service.DiscussionService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/discussions")
@CrossOrigin(origins = "*")
public class DiscussionController {

    @Autowired
    private DiscussionService discussionService;

    @PostMapping
    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<DiscussionResponse> createDiscussion(
            @Valid @RequestBody DiscussionRequest request
    ) {
        Long userId = 1L; // TODO: Extract from JWT token
        DiscussionResponse response = discussionService.createDiscussion(userId, request);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<DiscussionResponse> getDiscussionById(@PathVariable Long id) {
        DiscussionResponse response = discussionService.getDiscussionById(id);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/problem/{problemId}")
    public ResponseEntity<List<DiscussionResponse>> getDiscussionsByProblem(@PathVariable Long problemId) {
        List<DiscussionResponse> discussions = discussionService.getDiscussionsByProblem(problemId);
        return ResponseEntity.ok(discussions);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<Void> deleteDiscussion(@PathVariable Long id) {
        Long userId = 1L; // TODO: Extract from JWT token
        discussionService.deleteDiscussion(id, userId);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/{id}/upvote")
    public ResponseEntity<DiscussionResponse> upvoteDiscussion(@PathVariable Long id) {
        DiscussionResponse response = discussionService.upvoteDiscussion(id);
        return ResponseEntity.ok(response);
    }
}