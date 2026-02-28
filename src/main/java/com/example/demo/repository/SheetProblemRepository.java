package com.example.demo.repository;

import com.example.demo.entity.SheetProblem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SheetProblemRepository extends JpaRepository<SheetProblem, SheetProblem.SheetProblemId> {

    void deleteBySheetSheetIdAndProblemProblemId(Long sheetId, Long problemId);
}