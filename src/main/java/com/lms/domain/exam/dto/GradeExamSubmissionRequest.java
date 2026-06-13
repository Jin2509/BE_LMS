package com.lms.domain.exam.dto;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class GradeExamSubmissionRequest {
    @NotNull
    private Integer submissionId;
    private BigDecimal grade;
    private BigDecimal score;
    private BigDecimal points;
    private String feedback;
}
