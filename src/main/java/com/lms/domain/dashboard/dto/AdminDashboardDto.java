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
public class AdminDashboardDto {

    private int totalUsers;
    private int totalStudents;
    private int totalTeachers;
    private int totalCourses;
    private int activeCourses;
    private int pendingAssignments;
    private double monthlyGrowth;

    private List<ActivityLog> recentActivities;
    private List<SystemHealth> systemHealthList;

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class ActivityLog {
        private String id;
        private String action;
        private String user;
        private String timestamp;
        private String type;
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class SystemHealth {
        private String serviceName;
        private String status;
        private String message;
    }
}