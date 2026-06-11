package com.lms.domain.dashboard.service;

import com.lms.domain.dashboard.dto.AdminDashboardDto;
import com.lms.domain.dashboard.dto.StudentDashboardDto;
import com.lms.domain.dashboard.dto.TeacherDashboardDto;

public interface DashBoardService {

    AdminDashboardDto getAdminStats();

    TeacherDashboardDto getTeacherStats(Long teacherId);

    StudentDashboardDto getStudentStats(Long studentId);
}