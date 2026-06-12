package com.lms.domain.course.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CourseClassDto {
    private Integer id;
    private String name;
    private String semester;
    private Integer instructorId;
    private LocalDateTime createdAt;
}
