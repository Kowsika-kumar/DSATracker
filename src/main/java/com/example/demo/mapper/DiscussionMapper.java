package com.example.demo.mapper;

import com.example.demo.dto.request.DiscussionRequest;
import com.example.demo.dto.response.DiscussionResponse;
import com.example.demo.entity.Discussion;

public class DiscussionMapper {

    public static Discussion toEntity(DiscussionRequest request) {
        Discussion discussion = new Discussion();
        discussion.setTitle(request.getTitle());
        discussion.setContent(request.getContent());
        return discussion;
    }

    public static DiscussionResponse toResponse(Discussion discussion) {
        DiscussionResponse response = new DiscussionResponse();
        response.setId(discussion.getDiscussionId());
        response.setProblemId(discussion.getProblem() != null ? discussion.getProblem().getProblemId() : null);
        response.setUserId(discussion.getUser() != null ? discussion.getUser().getUserId() : null);
        response.setUsername(discussion.getUser() != null ? discussion.getUser().getUsername() : null);
        response.setTitle(discussion.getTitle());
        response.setContent(discussion.getContent());
        response.setUpvotes(discussion.getUpvotes());
        response.setCommentCount(discussion.getComments() != null ? discussion.getComments().size() : 0);
        response.setCreatedAt(discussion.getCreatedAt());
        return response;
    }
}