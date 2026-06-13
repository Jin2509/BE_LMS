package com.lms.domain.exam.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "exam_questions")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ExamQuestion {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "exam_id", nullable = false)
    private Exam exam;

    @Column(name = "text", columnDefinition = "NVARCHAR(MAX)", nullable = false)
    private String text;

    @Column(name = "type")
    @Builder.Default
    private String type = "essay";

    @Column(name = "points", precision = 5, scale = 2)
    @Builder.Default
    private BigDecimal points = BigDecimal.valueOf(1.00);

    @OneToMany(mappedBy = "question", cascade = CascadeType.ALL, orphanRemoval = true)
    @Builder.Default
    private Set<ExamAnswer> answers = new HashSet<>();
}
