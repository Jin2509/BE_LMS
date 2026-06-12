package com.lms.domain.exam.dto;

import jakarta.validation.constraints.NotBlank;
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
public class CreateExamQuestionRequest {
    @NotNull
    private Integer examId;
    @NotBlank
    private String text;
    private String type;
    private BigDecimal points;
}
