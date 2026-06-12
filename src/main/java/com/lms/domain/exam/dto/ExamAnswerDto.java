package com.lms.domain.exam.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ExamAnswerDto {
    private Integer id;
    private Integer submissionId;
    private Integer questionId;
    private String answerText;
    private String fileUrl;
    private BigDecimal score;
    private String feedback;
}
