package com.example.demo.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "companies")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Company {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String companyName;

    private String description;
    
    private String logoUrl;
    
    private Integer displayOrder;

    @OneToMany(mappedBy = "company", cascade = CascadeType.ALL)
    private List<ProblemCompany> problemCompanies = new ArrayList<>();
}
