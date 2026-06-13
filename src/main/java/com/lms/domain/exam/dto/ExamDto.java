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
public class ExamDto {
    private Integer id;
    private Integer courseId;
    private String name;
    private String description;
    private LocalDateTime date;
    private Integer duration;
    private BigDecimal totalPoints;
    private String status;
    private List<ExamQuestionDto> questions;
    private List<ExamAttachmentDto> attachments;
    private LocalDateTime createdAt;
}
