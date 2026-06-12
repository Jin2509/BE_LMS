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
public class CourseMaterialDto {
    private Long id;
    private Long chapterId;
    private String name;
    private String type;
    private String url;
    private String size;
    private LocalDateTime createdAt;
}
