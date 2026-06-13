package com.lms.domain.report.controller;

import com.lms.common.dto.ApiResponse;
import com.lms.domain.dashboard.dto.AdminDashboardDto;
import com.lms.domain.dashboard.service.DashBoardService;
import com.lms.security.Roles;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/reports")
@RequiredArgsConstructor
@PreAuthorize(Roles.AUTHENTICATED)
public class ReportController {

    private final DashBoardService dashBoardService;

    @GetMapping("/stats")
    public ApiResponse<AdminDashboardDto> getStats() {
        return ApiResponse.success(dashBoardService.getAdminStats());
    }
}
