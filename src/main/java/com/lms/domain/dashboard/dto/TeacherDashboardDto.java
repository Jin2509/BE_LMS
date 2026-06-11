package com.lms.domain.dashboard.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TeacherDashboardDto {

    private int totalStudents;
    private int activeCourses;
    private int pendingGrading;
    private String averageScore;

    private List<MonthlyProgress> monthlyProgressList;
    private List<CourseInfo> myCourses;
    private List<CourseStats> courseStatsList;

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class MonthlyProgress {
        private String id;
        private String month;
        private int students;
        private int assignments;
        private int exams;
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class CourseInfo {
        private Long id;
        private String title;
        private String category;
        private String image;
        private int totalLessons;
        private int totalStudents;
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class CourseStats {
        private Long id;
        private String title;
        private int totalStudents;
        private int completedStudents;
        private AssignmentStatus assignments;
        private ExamStatus exams;
        private String image;
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class AssignmentStatus {
        private int onTime;
        private int late;
        private int notSubmitted;
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class ExamStatus {
        private int participated;
        private int total;
    }
}