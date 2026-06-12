package com.lms.domain.assignment.dto;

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
public class AssignmentDto {
    private Integer id;
    private Integer courseId;
    private String name;
    private String description;
    private LocalDateTime dueDate;
    private BigDecimal maxScore;
    private LocalDateTime createdAt;
}
