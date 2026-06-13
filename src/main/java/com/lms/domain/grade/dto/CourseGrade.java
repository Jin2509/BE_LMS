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
public class CourseGrade {
    private Integer courseId;
    private String courseName;
    private BigDecimal midterm;
    private BigDecimal finalExam;
    private BigDecimal assignments;
    private BigDecimal participation;
    private BigDecimal gpa;
}

