package com.example.demo.service;

import com.example.demo.dto.request.SheetRequest;
import com.example.demo.dto.response.SheetResponse;
import com.example.demo.entity.Problem;
import com.example.demo.entity.Sheet;
import com.example.demo.entity.SheetProblem;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.mapper.SheetMapper;
import com.example.demo.repository.ProblemRepository;
import com.example.demo.repository.SheetProblemRepository;
import com.example.demo.repository.SheetRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class SheetService {

    @Autowired
    private SheetRepository sheetRepository;

    @Autowired
    private ProblemRepository problemRepository;

    @Autowired
    private SheetProblemRepository sheetProblemRepository;

    public SheetResponse createSheet(SheetRequest request) {
        Sheet sheet = SheetMapper.toEntity(request);
        sheet.setCreatedAt(LocalDateTime.now());
        Sheet savedSheet = sheetRepository.save(sheet);
        return SheetMapper.toResponse(savedSheet);
    }

    public SheetResponse getSheetById(Long sheetId) {
        Sheet sheet = sheetRepository.findById(sheetId)
                .orElseThrow(() -> new ResourceNotFoundException("Sheet not found with id: " + sheetId));
        return SheetMapper.toResponse(sheet);
    }

    public List<SheetResponse> getAllSheets() {
        return sheetRepository.findAll()
                .stream()
                .map(SheetMapper::toResponse)
                .collect(Collectors.toList());
    }

    public SheetResponse updateSheet(Long sheetId, SheetRequest request) {
        Sheet sheet = sheetRepository.findById(sheetId)
                .orElseThrow(() -> new ResourceNotFoundException("Sheet not found with id: " + sheetId));

        SheetMapper.updateEntity(sheet, request);
        Sheet updatedSheet = sheetRepository.save(sheet);
        return SheetMapper.toResponse(updatedSheet);
    }

    public void deleteSheet(Long sheetId) {
        Sheet sheet = sheetRepository.findById(sheetId)
                .orElseThrow(() -> new ResourceNotFoundException("Sheet not found with id: " + sheetId));
        sheetRepository.delete(sheet);
    }

    public void addProblemToSheet(Long sheetId, Long problemId, Integer orderIndex) {
        Sheet sheet = sheetRepository.findById(sheetId)
                .orElseThrow(() -> new ResourceNotFoundException("Sheet not found with id: " + sheetId));
        Problem problem = problemRepository.findById(problemId)
                .orElseThrow(() -> new ResourceNotFoundException("Problem not found with id: " + problemId));

        SheetProblem sheetProblem = new SheetProblem();

        SheetProblem.SheetProblemId id = new SheetProblem.SheetProblemId();
        id.setSheetId(sheetId);
        id.setProblemId(problemId);

        sheetProblem.setId(id);
        sheetProblem.setSheet(sheet);
        sheetProblem.setProblem(problem);
        sheetProblem.setProblemOrder(orderIndex);

        sheetProblemRepository.save(sheetProblem);
    }

    public void removeProblemFromSheet(Long sheetId, Long problemId) {
        sheetProblemRepository.deleteBySheetSheetIdAndProblemProblemId(sheetId, problemId);
    }
}