package com.lms.service;

import com.lms.dto.dashboard.AdminDashboardDto;
import com.lms.dto.dashboard.StudentDashboardDto;
import com.lms.dto.dashboard.TeacherDashboardDto;

public interface DashBoardService {

    AdminDashboardDto getAdminStats();

    TeacherDashboardDto getTeacherStats(Long teacherId);

    StudentDashboardDto getStudentStats(Long studentId);
}