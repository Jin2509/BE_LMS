package com.lms.domain.course.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CourseChapterDto {
    private Long id;
    private Long courseId;
    private String name;
    private Integer sortOrder;
}
