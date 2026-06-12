package com.lms.domain.assignment.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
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
public class CreateAssignmentRequest {
    @NotNull
    private Integer courseId;
    @NotBlank
    private String name;
    private String description;
    @NotNull
    private LocalDateTime dueDate;
    private BigDecimal maxScore;
}
