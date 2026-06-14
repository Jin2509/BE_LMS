package com.lms.domain.report.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TopStudentDto {
    private Integer rank;
    private String name;
    private Double gpa;
    private Integer completion;
}
