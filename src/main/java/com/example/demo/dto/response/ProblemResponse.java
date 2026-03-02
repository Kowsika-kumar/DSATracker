package com.example.demo.dto.response;

import java.util.List;

public class ProblemResponse {
    private Long id;
    private String title;
    private String description;
    private String difficulty;
    private Long topicId;
    private String topicName;
    private String leetcodeLink;
    private String gfgLink;
    private String videoSolutionLink;
    private String editorialLink;
    private List<String> companies;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getDifficulty() {
        return difficulty;
    }

    public void setDifficulty(String difficulty) {
        this.difficulty = difficulty;
    }

    public Long getTopicId() {
        return topicId;
    }

    public void setTopicId(Long topicId) {
        this.topicId = topicId;
    }

    public String getTopicName() {
        return topicName;
    }

    public void setTopicName(String topicName) {
        this.topicName = topicName;
    }

    public String getLeetcodeLink() {
        return leetcodeLink;
    }

    public void setLeetcodeLink(String leetcodeLink) {
        this.leetcodeLink = leetcodeLink;
    }

    public String getGfgLink() {
        return gfgLink;
    }

    public void setGfgLink(String gfgLink) {
        this.gfgLink = gfgLink;
    }

    public String getVideoSolutionLink() {
        return videoSolutionLink;
    }

    public void setVideoSolutionLink(String videoSolutionLink) {
        this.videoSolutionLink = videoSolutionLink;
    }

    public String getEditorialLink() {
        return editorialLink;
    }

    public void setEditorialLink(String editorialLink) {
        this.editorialLink = editorialLink;
    }

    public List<String> getCompanies() {
        return companies;
    }

    public void setCompanies(List<String> companies) {
        this.companies = companies;
    }
}