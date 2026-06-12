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
    private Long id;
    private String name;
    private String semester;
    private Long instructorId;
    private LocalDateTime createdAt;
}
