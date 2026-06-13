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
public class ClassMemberDto {
    private Integer id;
    private String studentId;
    private String name;
    private String email;
    private String phone;
    private String department;
    private LocalDateTime enrolledAt;
}
