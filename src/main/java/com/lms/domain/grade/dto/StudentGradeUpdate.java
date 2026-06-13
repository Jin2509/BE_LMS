package com.lms.domain.grade.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class StudentGradeUpdate {
    private Integer studentId;
    private BigDecimal midterm;
    private BigDecimal finalExam;
    private BigDecimal assignments;
    private BigDecimal participation;
}

