package com.lms.domain.exam.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ExamSubmissionDto {
    private Integer id;
    private Integer examId;
    private Integer studentId;
    private BigDecimal score;
    private Boolean passed;
    private LocalDateTime submittedAt;
}
