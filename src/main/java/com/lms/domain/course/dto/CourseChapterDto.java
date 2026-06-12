package com.lms.domain.course.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CourseChapterDto {
    private Integer id;
    private Integer courseId;
    private String name;
    private Integer sortOrder;
    private List<CourseMaterialDto> materials;
}
