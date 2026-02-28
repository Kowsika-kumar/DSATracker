package com.example.demo.service;

import com.example.demo.dto.request.UserProgressRequest;
import com.example.demo.dto.response.UserProgressResponse;
import com.example.demo.entity.Problem;
import com.example.demo.entity.User;
import com.example.demo.entity.UserProgress;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.mapper.UserProgressMapper;
import com.example.demo.repository.ProblemRepository;
import com.example.demo.repository.UserProgressRepository;
import com.example.demo.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class UserProgressService {

    @Autowired
    private UserProgressRepository userProgressRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private ProblemRepository problemRepository;

    public UserProgressResponse updateProgress(Long userId, UserProgressRequest request) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + userId));
        Problem problem = problemRepository.findById(request.getProblemId())
                .orElseThrow(() -> new ResourceNotFoundException("Problem not found with id: " + request.getProblemId()));

        UserProgress progress = userProgressRepository
                .findByUserAndProblem(user, problem)
                .orElse(new UserProgress());

        progress.setUser(user);
        progress.setProblem(problem);
        progress.setStatus(UserProgress.Status.valueOf(request.getStatus().toUpperCase()));

        if (progress.getStatus() == UserProgress.Status.SOLVED) {
            progress.setSolvedAt(LocalDateTime.now());
        }

        UserProgress savedProgress = userProgressRepository.save(progress);
        return UserProgressMapper.toResponse(savedProgress);
    }

    public List<UserProgressResponse> getUserProgress(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + userId));

        return userProgressRepository.findByUser(user)
                .stream()
                .map(UserProgressMapper::toResponse)
                .collect(Collectors.toList());
    }

    public List<UserProgressResponse> getUserProgressByStatus(Long userId, String status) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + userId));
        UserProgress.Status progressStatus = UserProgress.Status.valueOf(status.toUpperCase());

        return userProgressRepository.findByUserAndStatus(user, progressStatus)
                .stream()
                .map(UserProgressMapper::toResponse)
                .collect(Collectors.toList());
    }
}