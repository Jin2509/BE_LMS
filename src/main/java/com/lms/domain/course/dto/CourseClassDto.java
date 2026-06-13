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
    private Integer courseId;
    private String courseName;
    private Integer instructorId;
    private String instructorName;
    private String instructorEmail;
    private String instructorPhone;
    private Integer studentCount;
    private Integer courseCount;
    private LocalDateTime createdAt;
}
