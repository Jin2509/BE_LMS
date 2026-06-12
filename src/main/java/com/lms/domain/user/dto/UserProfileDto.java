package com.lms.domain.user.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UserProfileDto {

    private Integer id;
    private String name;
    private String email;
    private String role;
    private String phone;
    private String avatar;
    private String bio;
    private String address;
    private String department;

    private String studentId;
    private String enrolledYear;
    private int enrolledCourses;
    private String averageScore;

    private String teacherId;
    private String position;
    private String specialization;
    private int teachingCourses;
    private int totalStudents;

    private String joinYear;
    private String createdAt;
}