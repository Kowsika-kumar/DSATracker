package com.example.demo.repository;

import com.example.demo.entity.Problem;
import com.example.demo.entity.Topic;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ProblemRepository extends JpaRepository<Problem, Long> {

    List<Problem> findByTopic(Topic topic);

    List<Problem> findByDifficulty(Problem.Difficulty difficulty);
    
    Optional<Problem> findBySlug(String slug);
}