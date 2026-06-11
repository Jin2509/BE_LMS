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
public class StudentDashboardDto {

    private int enrolledCourses;
    private int inProgressCourses;
    private String averageScore;
    private String totalHours;

    private List<ContributionData> contributionData;
    private List<WeeklyStats> weeklyStats;

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class ContributionData {
        private String date;
        private int count;
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class WeeklyStats {
        private String id;
        private String name;
        private double hours;
    }
}