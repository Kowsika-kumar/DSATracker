package com.example.demo.mapper;

import com.example.demo.dto.request.ProblemRequest;
import com.example.demo.dto.response.ProblemResponse;
import com.example.demo.entity.Problem;

import java.util.stream.Collectors;

public class ProblemMapper {

    public static Problem toEntity(ProblemRequest request) {
        Problem problem = new Problem();
        problem.setTitle(request.getTitle());
        problem.setDescription(request.getDescription());
        problem.setDifficulty(Problem.Difficulty.valueOf(request.getDifficulty()));
        problem.setLeetCodeLink(request.getLeetcodeLink());
        problem.setGfgLink(request.getGfgLink());
        problem.setVideoLink(request.getVideoSolutionLink());
        problem.setSolutionLink(request.getEditorialLink());
        return problem;
    }

    public static ProblemResponse toResponse(Problem problem) {
        ProblemResponse response = new ProblemResponse();
        response.setId(problem.getProblemId());
        response.setTitle(problem.getTitle());
        response.setDescription(problem.getDescription());
        response.setDifficulty(problem.getDifficulty().toString());
        response.setTopicId(problem.getTopic() != null ? problem.getTopic().getTopicId() : null);
        response.setTopicName(problem.getTopic() != null ? problem.getTopic().getTopicName() : null);
        response.setLeetcodeLink(problem.getLeetCodeLink());
        response.setGfgLink(problem.getGfgLink());
        response.setVideoSolutionLink(problem.getVideoLink());
        response.setEditorialLink(problem.getSolutionLink());
        
        // Extract company names from problem companies
        if (problem.getProblemCompanies() != null) {
            response.setCompanies(
                problem.getProblemCompanies().stream()
                    .map(pc -> pc.getCompany().getCompanyName())
                    .collect(Collectors.toList())
            );
        }
        
        return response;
    }

    public static void updateEntity(Problem problem, ProblemRequest request) {
        problem.setTitle(request.getTitle());
        problem.setDescription(request.getDescription());
        problem.setDifficulty(Problem.Difficulty.valueOf(request.getDifficulty()));
        problem.setLeetCodeLink(request.getLeetcodeLink());
        problem.setGfgLink(request.getGfgLink());
        problem.setVideoLink(request.getVideoSolutionLink());
        problem.setSolutionLink(request.getEditorialLink());
    }
}