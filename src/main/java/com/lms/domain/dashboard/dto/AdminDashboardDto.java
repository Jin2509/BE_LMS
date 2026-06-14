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
    private int totalClasses;
    private int totalCourses;
    private int totalAssignments;
    private int totalExams;
    private int totalDiscussions;
    private double completionRate;
    private int monthlySubmissions;
    private int activeUsers;
    private int newUsersToday;
}
