package com.example.demo.service;

import com.example.demo.dto.request.ProblemRequest;
import com.example.demo.dto.response.ProblemResponse;
import com.example.demo.entity.Problem;
import com.example.demo.entity.Topic;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.mapper.ProblemMapper;
import com.example.demo.repository.ProblemRepository;
import com.example.demo.repository.TopicRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ProblemService {

    @Autowired
    private ProblemRepository problemRepository;

    @Autowired
    private TopicRepository topicRepository;

    public ProblemResponse createProblem(ProblemRequest request) {
        Problem problem = ProblemMapper.toEntity(request);
        
        // Generate slug from title
        String slug = generateSlug(request.getTitle());
        problem.setSlug(slug);

        if (request.getTopicId() != null) {
            Topic topic = topicRepository.findById(request.getTopicId())
                    .orElseThrow(() -> new ResourceNotFoundException("Topic not found with id: " + request.getTopicId()));
            problem.setTopic(topic);
        }

        Problem savedProblem = problemRepository.save(problem);
        return ProblemMapper.toResponse(savedProblem);
    }
    
    private String generateSlug(String title) {
        return title.toLowerCase()
                .replaceAll("[^a-z0-9\\s-]", "")
                .replaceAll("\\s+", "-")
                .replaceAll("-+", "-")
                .trim();
    }

    public ProblemResponse getProblemById(Long problemId) {
        Problem problem = problemRepository.findById(problemId)
                .orElseThrow(() -> new ResourceNotFoundException("Problem not found with id: " + problemId));
        return ProblemMapper.toResponse(problem);
    }

    public List<ProblemResponse> getAllProblems() {
        return problemRepository.findAll()
                .stream()
                .map(ProblemMapper::toResponse)
                .collect(Collectors.toList());
    }

    public List<ProblemResponse> getProblemsByTopic(Long topicId) {
        Topic topic = topicRepository.findById(topicId)
                .orElseThrow(() -> new ResourceNotFoundException("Topic not found with id: " + topicId));
        return problemRepository.findByTopic(topic)
                .stream()
                .map(ProblemMapper::toResponse)
                .collect(Collectors.toList());
    }

    public List<ProblemResponse> getProblemsByDifficulty(String difficulty) {
        Problem.Difficulty diff = Problem.Difficulty.valueOf(difficulty.toUpperCase());
        return problemRepository.findByDifficulty(diff)
                .stream()
                .map(ProblemMapper::toResponse)
                .collect(Collectors.toList());
    }

    public ProblemResponse updateProblem(Long problemId, ProblemRequest request) {
        Problem problem = problemRepository.findById(problemId)
                .orElseThrow(() -> new ResourceNotFoundException("Problem not found with id: " + problemId));

        ProblemMapper.updateEntity(problem, request);
        
        // Regenerate slug if title changed
        if (request.getTitle() != null && !request.getTitle().isEmpty()) {
            String slug = generateSlug(request.getTitle());
            problem.setSlug(slug);
        }

        if (request.getTopicId() != null) {
            Topic topic = topicRepository.findById(request.getTopicId())
                    .orElseThrow(() -> new ResourceNotFoundException("Topic not found with id: " + request.getTopicId()));
            problem.setTopic(topic);
        }

        Problem updatedProblem = problemRepository.save(problem);
        return ProblemMapper.toResponse(updatedProblem);
    }

    public void deleteProblem(Long problemId) {
        Problem problem = problemRepository.findById(problemId)
                .orElseThrow(() -> new ResourceNotFoundException("Problem not found with id: " + problemId));
        problemRepository.delete(problem);
    }
}