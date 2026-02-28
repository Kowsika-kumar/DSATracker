package com.example.demo.mapper;

import com.example.demo.dto.request.TopicRequest;
import com.example.demo.dto.response.TopicResponse;
import com.example.demo.entity.Topic;

public class TopicMapper {

    public static Topic toEntity(TopicRequest request) {
        Topic topic = new Topic();
        topic.setTopicName(request.getTopicName());
        topic.setDescription(request.getDescription());
        topic.setIconUrl(request.getIconUrl());
        topic.setDisplayOrder(request.getDisplayOrder());
        return topic;
    }

    public static TopicResponse toResponse(Topic topic) {
        TopicResponse response = new TopicResponse();
        response.setId(topic.getTopicId());
        response.setTopicName(topic.getTopicName());
        response.setDescription(topic.getDescription());
        response.setIconUrl(topic.getIconUrl());
        response.setDisplayOrder(topic.getDisplayOrder());
        response.setProblemCount(topic.getProblems() != null ? topic.getProblems().size() : 0);
        return response;
    }

    public static void updateEntity(Topic topic, TopicRequest request) {
        topic.setTopicName(request.getTopicName());
        topic.setDescription(request.getDescription());
        topic.setIconUrl(request.getIconUrl());
        topic.setDisplayOrder(request.getDisplayOrder());
    }
}