package com.lms.domain.exam.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ExamSubmissionDto {
    private Integer id;
    private Integer examId;
    private Integer studentId;
    private String studentName;
    private BigDecimal score;
    private Boolean passed;
    private String feedback;
    private List<ExamAnswerDto> answers;
    private LocalDateTime submittedAt;
}
