package com.example.demo.controller;

import com.example.demo.dto.request.SheetRequest;
import com.example.demo.dto.response.SheetResponse;
import com.example.demo.service.SheetService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/sheets")
@CrossOrigin(origins = "*")
public class SheetController {

    @Autowired
    private SheetService sheetService;

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<SheetResponse> createSheet(@Valid @RequestBody SheetRequest request) {
        SheetResponse response = sheetService.createSheet(request);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<SheetResponse> getSheetById(@PathVariable Long id) {
        SheetResponse response = sheetService.getSheetById(id);
        return ResponseEntity.ok(response);
    }

    @GetMapping
    public ResponseEntity<List<SheetResponse>> getAllSheets() {
        List<SheetResponse> sheets = sheetService.getAllSheets();
        return ResponseEntity.ok(sheets);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<SheetResponse> updateSheet(
            @PathVariable Long id,
            @Valid @RequestBody SheetRequest request
    ) {
        SheetResponse response = sheetService.updateSheet(id, request);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> deleteSheet(@PathVariable Long id) {
        sheetService.deleteSheet(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/{sheetId}/problems/{problemId}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> addProblemToSheet(
            @PathVariable Long sheetId,
            @PathVariable Long problemId,
            @RequestParam Integer orderIndex
    ) {
        sheetService.addProblemToSheet(sheetId, problemId, orderIndex);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/{sheetId}/problems/{problemId}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> removeProblemFromSheet(
            @PathVariable Long sheetId,
            @PathVariable Long problemId
    ) {
        sheetService.removeProblemFromSheet(sheetId, problemId);
        return ResponseEntity.noContent().build();
    }
}