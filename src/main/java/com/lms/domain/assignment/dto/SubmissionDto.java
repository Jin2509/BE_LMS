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
public class SubmissionDto {
    private Integer id;
    private Integer assignmentId;
    private Integer studentId;
    private String fileUrl;
    private String note;
    private BigDecimal grade;
    private String feedback;
    private String status;
    private LocalDateTime submittedAt;
    private LocalDateTime updatedAt;
}
