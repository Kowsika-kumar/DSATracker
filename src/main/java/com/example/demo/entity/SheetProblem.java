package com.example.demo.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Entity
@Table(name = "sheet_problems")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class SheetProblem {

    @EmbeddedId
    private SheetProblemId id;

    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("sheetId")
    @JoinColumn(name = "sheet_id")
    private Sheet sheet;

    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("problemId")
    @JoinColumn(name = "problem_id")
    private Problem problem;

    @Column(name = "problem_order", nullable = false)
    private Integer problemOrder;

    @Embeddable
    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class SheetProblemId implements Serializable {
        @Column(name = "sheet_id")
        private Long sheetId;

        @Column(name = "problem_id")
        private Long problemId;
    }
}
