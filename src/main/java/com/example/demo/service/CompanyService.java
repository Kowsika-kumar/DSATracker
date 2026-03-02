package com.example.demo.service;

import com.example.demo.dto.request.CompanyRequest;
import com.example.demo.dto.response.CompanyResponse;
import com.example.demo.dto.response.ProblemResponse;
import com.example.demo.entity.Company;
import com.example.demo.entity.Problem;
import com.example.demo.entity.ProblemCompany;
import com.example.demo.entity.Topic;
import com.example.demo.repository.CompanyRepository;
import com.example.demo.repository.ProblemCompanyRepository;
import com.example.demo.repository.ProblemRepository;
import com.example.demo.repository.TopicRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class CompanyService {

    @Autowired
    private CompanyRepository companyRepository;

    @Autowired
    private ProblemRepository problemRepository;

    @Autowired
    private ProblemCompanyRepository problemCompanyRepository;

    @Autowired
    private TopicRepository topicRepository;

    public List<CompanyResponse> getAllCompanies() {
        return companyRepository.findAll().stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    public CompanyResponse getCompanyById(Long id) {
        Company company = companyRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Company not found"));
        return mapToResponse(company);
    }

    public List<ProblemResponse> getCompanyProblems(Long companyId) {
        Company company = companyRepository.findById(companyId)
                .orElseThrow(() -> new RuntimeException("Company not found"));
        
        List<ProblemCompany> problemCompanies = problemCompanyRepository.findByCompanyId(companyId);
        
        return problemCompanies.stream()
                .map(pc -> {
                    Problem problem = pc.getProblem();
                    ProblemResponse response = new ProblemResponse();
                    response.setId(problem.getProblemId());
                    response.setTitle(problem.getTitle());
                    response.setDescription(problem.getDescription());
                    response.setDifficulty(problem.getDifficulty() != null ? problem.getDifficulty().toString() : null);
                    response.setLeetcodeLink(problem.getLeetCodeLink());
                    response.setGfgLink(problem.getGfgLink());
                    response.setVideoSolutionLink(problem.getVideoLink());
                    response.setEditorialLink(problem.getSolutionLink());
                    
                    if (problem.getTopic() != null) {
                        response.setTopicId(problem.getTopic().getTopicId());
                        response.setTopicName(problem.getTopic().getTopicName());
                    }
                    
                    return response;
                })
                .collect(Collectors.toList());
    }

    @Transactional
    public CompanyResponse createCompany(CompanyRequest request) {
        Company company = new Company();
        company.setCompanyName(request.getCompanyName());
        company.setDescription(request.getDescription());
        company.setLogoUrl(request.getLogoUrl());
        company.setDisplayOrder(request.getDisplayOrder());
        
        company = companyRepository.save(company);
        return mapToResponse(company);
    }

    @Transactional
    public CompanyResponse updateCompany(Long id, CompanyRequest request) {
        Company company = companyRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Company not found"));
        
        company.setCompanyName(request.getCompanyName());
        company.setDescription(request.getDescription());
        company.setLogoUrl(request.getLogoUrl());
        company.setDisplayOrder(request.getDisplayOrder());
        
        company = companyRepository.save(company);
        return mapToResponse(company);
    }

    @Transactional
    public void deleteCompany(Long id) {
        companyRepository.deleteById(id);
    }

    @Transactional
    public String importCompanyProblems(String companyName, MultipartFile file) {
        try {
            // Get or create company
            Company company = companyRepository.findByCompanyName(companyName)
                    .orElseGet(() -> {
                        Company newCompany = new Company();
                        newCompany.setCompanyName(companyName);
                        return companyRepository.save(newCompany);
                    });

            BufferedReader reader = new BufferedReader(
                    new InputStreamReader(file.getInputStream(), StandardCharsets.UTF_8));

            String line;
            int count = 0;
            int skipped = 0;
            boolean isFirstLine = true;

            while ((line = reader.readLine()) != null) {
                if (isFirstLine) {
                    isFirstLine = false;
                    continue; // Skip header
                }

                String[] fields = parseCSVLine(line);
                if (fields.length < 5) {
                    skipped++;
                    continue;
                }

                try {
                    String difficulty = fields[0].trim();
                    String title = fields[1].trim();
                    Double frequency = parseDouble(fields[2].trim());
                    Double acceptanceRate = parseDouble(fields[3].trim());
                    String link = fields[4].trim();
                    String topicsStr = fields.length > 5 ? fields[5].trim() : "";

                    // Find or create problem
                    String slug = generateSlug(title);
                    Problem problem = problemRepository.findBySlug(slug).orElseGet(() -> {
                        Problem newProblem = new Problem();
                        newProblem.setTitle(title);
                        newProblem.setSlug(slug);
                        newProblem.setDifficulty(Problem.Difficulty.valueOf(difficulty.toUpperCase()));
                        newProblem.setLeetCodeLink(link);
                        newProblem.setAcceptanceRate(acceptanceRate);
                        
                        // Parse and assign topics
                        if (!topicsStr.isEmpty()) {
                            String[] topicNames = topicsStr.split(",");
                            if (topicNames.length > 0) {
                                String firstTopicName = topicNames[0].trim();
                                Topic topic = topicRepository.findByTopicName(firstTopicName)
                                        .orElseGet(() -> {
                                            Topic newTopic = new Topic();
                                            newTopic.setTopicName(firstTopicName);
                                            return topicRepository.save(newTopic);
                                        });
                                newProblem.setTopic(topic);
                            }
                        }
                        
                        return problemRepository.save(newProblem);
                    });

                    // Create problem-company relationship
                    Optional<ProblemCompany> existing = problemCompanyRepository
                            .findByProblemProblemIdAndCompanyId(problem.getProblemId(), company.getId());

                    if (existing.isEmpty()) {
                        ProblemCompany pc = new ProblemCompany();
                        pc.setProblem(problem);
                        pc.setCompany(company);
                        pc.setFrequency(frequency);
                        pc.setAcceptanceRate(acceptanceRate);
                        problemCompanyRepository.save(pc);
                        count++;
                    } else {
                        // Update existing
                        ProblemCompany pc = existing.get();
                        pc.setFrequency(frequency);
                        pc.setAcceptanceRate(acceptanceRate);
                        problemCompanyRepository.save(pc);
                        count++;
                    }
                } catch (Exception e) {
                    skipped++;
                }
            }

            reader.close();
            return String.format("Imported %d problems for %s (skipped %d)", count, companyName, skipped);
        } catch (Exception e) {
            throw new RuntimeException("Failed to import CSV: " + e.getMessage());
        }
    }

    private String[] parseCSVLine(String line) {
        List<String> result = new ArrayList<>();
        StringBuilder current = new StringBuilder();
        boolean inQuotes = false;

        for (char c : line.toCharArray()) {
            if (c == '"') {
                inQuotes = !inQuotes;
            } else if (c == ',' && !inQuotes) {
                result.add(current.toString());
                current = new StringBuilder();
            } else {
                current.append(c);
            }
        }
        result.add(current.toString());

        return result.toArray(new String[0]);
    }

    private Double parseDouble(String value) {
        try {
            return Double.parseDouble(value);
        } catch (Exception e) {
            return 0.0;
        }
    }

    private String generateSlug(String title) {
        return title.toLowerCase()
                .replaceAll("[^a-z0-9\\s-]", "")
                .replaceAll("\\s+", "-")
                .replaceAll("-+", "-")
                .trim();
    }

    private CompanyResponse mapToResponse(Company company) {
        CompanyResponse response = new CompanyResponse();
        response.setId(company.getId());
        response.setCompanyName(company.getCompanyName());
        response.setDescription(company.getDescription());
        response.setLogoUrl(company.getLogoUrl());
        response.setDisplayOrder(company.getDisplayOrder());
        
        // Count problems for this company
        long count = problemCompanyRepository.findByCompanyId(company.getId()).size();
        response.setProblemCount(count);
        
        return response;
    }
}
