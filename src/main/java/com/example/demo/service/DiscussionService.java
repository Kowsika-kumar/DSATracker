package com.example.demo.service;

import com.example.demo.dto.request.DiscussionRequest;
import com.example.demo.dto.response.DiscussionResponse;
import com.example.demo.entity.Discussion;
import com.example.demo.entity.Problem;
import com.example.demo.entity.User;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.exception.UnauthorizedException;
import com.example.demo.mapper.DiscussionMapper;
import com.example.demo.repository.DiscussionRepository;
import com.example.demo.repository.ProblemRepository;
import com.example.demo.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class DiscussionService {

    @Autowired
    private DiscussionRepository discussionRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private ProblemRepository problemRepository;

    public DiscussionResponse createDiscussion(Long userId, DiscussionRequest request) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + userId));
        Problem problem = problemRepository.findById(request.getProblemId())
                .orElseThrow(() -> new ResourceNotFoundException("Problem not found with id: " + request.getProblemId()));

        Discussion discussion = DiscussionMapper.toEntity(request);
        discussion.setUser(user);
        discussion.setProblem(problem);
        discussion.setUpvotes(0);
        discussion.setCreatedAt(LocalDateTime.now());

        Discussion savedDiscussion = discussionRepository.save(discussion);
        return DiscussionMapper.toResponse(savedDiscussion);
    }

    public DiscussionResponse getDiscussionById(Long discussionId) {
        Discussion discussion = discussionRepository.findById(discussionId)
                .orElseThrow(() -> new ResourceNotFoundException("Discussion not found with id: " + discussionId));
        return DiscussionMapper.toResponse(discussion);
    }

    public List<DiscussionResponse> getDiscussionsByProblem(Long problemId) {
        Problem problem = problemRepository.findById(problemId)
                .orElseThrow(() -> new ResourceNotFoundException("Problem not found with id: " + problemId));

        return discussionRepository.findByProblem(problem)
                .stream()
                .map(DiscussionMapper::toResponse)
                .collect(Collectors.toList());
    }

    public void deleteDiscussion(Long discussionId, Long userId) {
        Discussion discussion = discussionRepository.findById(discussionId)
                .orElseThrow(() -> new ResourceNotFoundException("Discussion not found with id: " + discussionId));

        if (!discussion.getUser().getUserId().equals(userId)) {
            throw new UnauthorizedException("You are not authorized to delete this discussion");
        }

        discussionRepository.delete(discussion);
    }

    public DiscussionResponse upvoteDiscussion(Long discussionId) {
        Discussion discussion = discussionRepository.findById(discussionId)
                .orElseThrow(() -> new ResourceNotFoundException("Discussion not found with id: " + discussionId));

        discussion.setUpvotes(discussion.getUpvotes() + 1);
        Discussion updatedDiscussion = discussionRepository.save(discussion);
        return DiscussionMapper.toResponse(updatedDiscussion);
    }
}