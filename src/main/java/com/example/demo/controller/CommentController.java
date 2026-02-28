package com.example.demo.controller;

import com.example.demo.dto.request.CommentRequest;
import com.example.demo.dto.response.CommentResponse;
import com.example.demo.service.CommentService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/comments")
@CrossOrigin(origins = "*")
public class CommentController {

    @Autowired
    private CommentService commentService;

    @PostMapping
    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<CommentResponse> createComment(@Valid @RequestBody CommentRequest request) {
        Long userId = 1L; // TODO: Extract from JWT token
        CommentResponse response = commentService.createComment(userId, request);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @GetMapping("/discussion/{discussionId}")
    public ResponseEntity<List<CommentResponse>> getCommentsByDiscussion(@PathVariable Long discussionId) {
        List<CommentResponse> comments = commentService.getCommentsByDiscussion(discussionId);
        return ResponseEntity.ok(comments);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<Void> deleteComment(@PathVariable Long id) {
        Long userId = 1L; // TODO: Extract from JWT token
        commentService.deleteComment(id, userId);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/{id}/upvote")
    public ResponseEntity<CommentResponse> upvoteComment(@PathVariable Long id) {
        CommentResponse response = commentService.upvoteComment(id);
        return ResponseEntity.ok(response);
    }
}