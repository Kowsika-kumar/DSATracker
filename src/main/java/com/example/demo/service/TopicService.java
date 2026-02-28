package com.example.demo.service;

import com.example.demo.dto.request.TopicRequest;
import com.example.demo.dto.response.TopicResponse;
import com.example.demo.entity.Topic;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.mapper.TopicMapper;
import com.example.demo.repository.TopicRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class TopicService {

    @Autowired
    private TopicRepository topicRepository;

    public TopicResponse createTopic(TopicRequest request) {
        Topic topic = TopicMapper.toEntity(request);
        Topic savedTopic = topicRepository.save(topic);
        return TopicMapper.toResponse(savedTopic);
    }

    public TopicResponse getTopicById(Long topicId) {
        Topic topic = topicRepository.findById(topicId)
                .orElseThrow(() -> new ResourceNotFoundException("Topic not found with id: " + topicId));
        return TopicMapper.toResponse(topic);
    }

    public List<TopicResponse> getAllTopics() {
        return topicRepository.findAll()
                .stream()
                .map(TopicMapper::toResponse)
                .collect(Collectors.toList());
    }

    public TopicResponse updateTopic(Long topicId, TopicRequest request) {
        Topic topic = topicRepository.findById(topicId)
                .orElseThrow(() -> new ResourceNotFoundException("Topic not found with id: " + topicId));

        TopicMapper.updateEntity(topic, request);
        Topic updatedTopic = topicRepository.save(topic);
        return TopicMapper.toResponse(updatedTopic);
    }

    public void deleteTopic(Long topicId) {
        Topic topic = topicRepository.findById(topicId)
                .orElseThrow(() -> new ResourceNotFoundException("Topic not found with id: " + topicId));
        topicRepository.delete(topic);
    }
}