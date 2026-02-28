package com.example.demo.repository;

import com.example.demo.entity.Problem;
import com.example.demo.entity.User;
import com.example.demo.entity.UserProgress;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserProgressRepository extends JpaRepository<UserProgress, Long> {

    Optional<UserProgress> findByUserAndProblem(User user, Problem problem);

    List<UserProgress> findByUser(User user);

    List<UserProgress> findByUserAndStatus(User user, UserProgress.Status status);
}