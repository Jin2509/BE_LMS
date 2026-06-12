package com.lms.domain.exam.dto;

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
public class CreateExamRequest {
    @NotNull
    private Integer courseId;
    @NotBlank
    private String name;
    private String description;
    @NotNull
    private LocalDateTime date;
    @NotNull
    private Integer duration;
    private BigDecimal totalPoints;
}
