package com.lms.domain.dashboard.controller;

import com.lms.domain.dashboard.dto.AdminDashboardDto;
import com.lms.domain.dashboard.dto.StudentDashboardDto;
import com.lms.domain.dashboard.dto.TeacherDashboardDto;
import com.lms.domain.dashboard.service.DashBoardService;
import com.lms.security.Roles;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/dashboard")
@RequiredArgsConstructor
@PreAuthorize(Roles.AUTHENTICATED)
public class DashBoardController {

    private final DashBoardService dashBoardService;

    @GetMapping("/admin")
    @PreAuthorize(Roles.ADMIN_ONLY)
    public ResponseEntity<AdminDashboardDto> getAdminDashboard() {
        return ResponseEntity.ok(dashBoardService.getAdminStats());
    }

    @GetMapping("/teacher/{id}")
    @PreAuthorize(Roles.ADMIN_OR_TEACHER)
    public ResponseEntity<TeacherDashboardDto> getTeacherDashboard(@PathVariable("id") Long id) {
        return ResponseEntity.ok(dashBoardService.getTeacherStats(id));
    }

    @GetMapping("/student/{id}")
    @PreAuthorize(Roles.ALL_ROLES)
    public ResponseEntity<StudentDashboardDto> getStudentDashboard(@PathVariable("id") Long id) {
        return ResponseEntity.ok(dashBoardService.getStudentStats(id));
    }
}