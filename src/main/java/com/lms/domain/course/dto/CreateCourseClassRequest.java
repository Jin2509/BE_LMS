package com.lms.domain.course.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CreateCourseClassRequest {
    @NotBlank
    private String name;
    @NotBlank
    private String semester;
    private Integer courseId;
    private Integer instructorId;
    private List<String> studentIds;
}
