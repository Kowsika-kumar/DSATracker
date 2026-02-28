package com.example.demo.mapper;

import com.example.demo.dto.request.CommentRequest;
import com.example.demo.dto.response.CommentResponse;
import com.example.demo.entity.Comment;

public class CommentMapper {

    public static Comment toEntity(CommentRequest request) {
        Comment comment = new Comment();
        comment.setContent(request.getContent());
        return comment;
    }

    public static CommentResponse toResponse(Comment comment) {
        CommentResponse response = new CommentResponse();
        response.setId(comment.getCommentId());
        response.setDiscussionId(comment.getDiscussion() != null ? comment.getDiscussion().getDiscussionId() : null);
        response.setUserId(comment.getUser() != null ? comment.getUser().getUserId() : null);
        response.setUsername(comment.getUser() != null ? comment.getUser().getUsername() : null);
        response.setContent(comment.getContent());
        response.setUpvotes(comment.getUpvotes());
        response.setCreatedAt(comment.getCreatedAt());
        return response;
    }
}