package com.lms.domain.course.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CreateCourseMaterialRequest {
    @NotNull
    private Integer chapterId;
    @NotBlank
    private String name;
    @NotBlank
    private String type;
    private String url;
    private String size;
}
