package com.example.demo.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "problem_companies")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProblemCompany {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "problem_id")
    private Problem problem;

    @ManyToOne
    @JoinColumn(name = "company_id")
    private Company company;

    private Double frequency;  // From CSV
    
    private Double acceptanceRate;  // From CSV
}
