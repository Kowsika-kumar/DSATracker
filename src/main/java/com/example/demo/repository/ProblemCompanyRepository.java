package com.example.demo.repository;

import com.example.demo.entity.ProblemCompany;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ProblemCompanyRepository extends JpaRepository<ProblemCompany, Long> {
    List<ProblemCompany> findByCompanyId(Long companyId);
    List<ProblemCompany> findByProblemProblemId(Long problemId);
    Optional<ProblemCompany> findByProblemProblemIdAndCompanyId(Long problemId, Long companyId);
}
