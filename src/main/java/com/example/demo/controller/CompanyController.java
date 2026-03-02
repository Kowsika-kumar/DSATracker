package com.example.demo.controller;

import com.example.demo.dto.request.CompanyRequest;
import com.example.demo.dto.response.CompanyResponse;
import com.example.demo.dto.response.ProblemResponse;
import com.example.demo.service.CompanyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("/api/companies")
public class CompanyController {

    @Autowired
    private CompanyService companyService;

    @GetMapping
    public ResponseEntity<List<CompanyResponse>> getAllCompanies() {
        return ResponseEntity.ok(companyService.getAllCompanies());
    }

    @GetMapping("/{id}")
    public ResponseEntity<CompanyResponse> getCompanyById(@PathVariable Long id) {
        return ResponseEntity.ok(companyService.getCompanyById(id));
    }

    @GetMapping("/{id}/problems")
    public ResponseEntity<List<ProblemResponse>> getCompanyProblems(@PathVariable Long id) {
        return ResponseEntity.ok(companyService.getCompanyProblems(id));
    }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<CompanyResponse> createCompany(@RequestBody CompanyRequest request) {
        return ResponseEntity.ok(companyService.createCompany(request));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<CompanyResponse> updateCompany(
            @PathVariable Long id,
            @RequestBody CompanyRequest request
    ) {
        return ResponseEntity.ok(companyService.updateCompany(id, request));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> deleteCompany(@PathVariable Long id) {
        companyService.deleteCompany(id);
        return ResponseEntity.ok().build();
    }

    @PostMapping("/import")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<String> importCompanyProblems(
            @RequestParam("companyName") String companyName,
            @RequestParam("file") MultipartFile file
    ) {
        String result = companyService.importCompanyProblems(companyName, file);
        return ResponseEntity.ok(result);
    }

    @PostMapping("/import-bulk")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<String> importBulkCompanyProblems(
            @RequestParam("files") List<MultipartFile> files,
            @RequestParam("companyNames") List<String> companyNames
    ) {
        if (files.size() != companyNames.size()) {
            return ResponseEntity.badRequest().body("Files and company names count mismatch");
        }

        StringBuilder result = new StringBuilder();
        int totalImported = 0;
        
        for (int i = 0; i < files.size(); i++) {
            try {
                String importResult = companyService.importCompanyProblems(companyNames.get(i), files.get(i));
                result.append(importResult).append("\n");
                totalImported++;
            } catch (Exception e) {
                result.append("Failed to import ").append(companyNames.get(i))
                      .append(": ").append(e.getMessage()).append("\n");
            }
        }
        
        return ResponseEntity.ok("Successfully imported " + totalImported + " out of " + files.size() + " files.\n" + result.toString());
    }
}
