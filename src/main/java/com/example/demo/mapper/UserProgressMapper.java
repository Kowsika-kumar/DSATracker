package com.example.demo.mapper;

import com.example.demo.dto.response.UserProgressResponse;
import com.example.demo.entity.UserProgress;

public class UserProgressMapper {

    public static UserProgressResponse toResponse(UserProgress userProgress) {
        UserProgressResponse response = new UserProgressResponse();
        response.setProblemId(userProgress.getProblem() != null ? userProgress.getProblem().getProblemId() : null);
        response.setProblemTitle(userProgress.getProblem() != null ? userProgress.getProblem().getTitle() : null);
        response.setStatus(userProgress.getStatus().toString());
        response.setDifficulty(userProgress.getProblem() != null ? userProgress.getProblem().getDifficulty().toString() : null);
        return response;
    }
}