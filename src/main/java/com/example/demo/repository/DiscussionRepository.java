package com.example.demo.repository;

import com.example.demo.entity.Discussion;
import com.example.demo.entity.Problem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DiscussionRepository extends JpaRepository<Discussion, Long> {

    List<Discussion> findByProblem(Problem problem);
}