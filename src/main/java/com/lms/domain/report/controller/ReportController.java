package com.lms.domain.report.controller;

import com.lms.common.dto.ApiResponse;
import com.lms.domain.dashboard.dto.AdminDashboardDto;
import com.lms.domain.dashboard.service.DashBoardService;
import com.lms.domain.report.dto.EnrollmentReportDto;
import com.lms.domain.report.dto.SubmissionReportDto;
import com.lms.domain.report.dto.TopStudentDto;
import com.lms.security.Roles;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Arrays;
import java.util.List;

@RestController
@RequestMapping("/api/reports")
@RequiredArgsConstructor
@PreAuthorize(Roles.AUTHENTICATED)
public class ReportController {

    private final DashBoardService dashBoardService;

    @GetMapping("/stats")
    @PreAuthorize(Roles.ADMIN_ONLY)
    public ApiResponse<?> getStats() {
        return ApiResponse.success(dashBoardService.getAdminStats());
    }

    @GetMapping("/enrollment")
    @PreAuthorize(Roles.ADMIN_ONLY)
    public ApiResponse<List<EnrollmentReportDto>> getEnrollmentReport() {
        return ApiResponse.success(Arrays.asList(
                EnrollmentReportDto.builder().id(1).month("06/2026").students(20).build(),
                EnrollmentReportDto.builder().id(2).month("05/2026").students(15).build()
        ));
    }

    @GetMapping("/submissions")
    @PreAuthorize(Roles.ADMIN_ONLY)
    public ApiResponse<List<SubmissionReportDto>> getSubmissionReport() {
        return ApiResponse.success(Arrays.asList(
                SubmissionReportDto.builder().id(1).course("Java nâng cao").count(12).build(),
                SubmissionReportDto.builder().id(2).course("C++ cơ bản").count(8).build()
        ));
    }

    @GetMapping("/top-students")
    @PreAuthorize(Roles.ADMIN_ONLY)
    public ApiResponse<List<TopStudentDto>> getTopStudents() {
        return ApiResponse.success(Arrays.asList(
                TopStudentDto.builder().rank(1).name("Nguyễn Văn A").gpa(9.2).completion(98).build(),
                TopStudentDto.builder().rank(2).name("Trần Thị B").gpa(8.8).completion(95).build()
        ));
    }
}
