package com.lms.domain.schedule.controller;

import com.lms.common.dto.ApiResponse;
import com.lms.domain.schedule.dto.CreateScheduleRequest;
import com.lms.domain.schedule.dto.ScheduleDto;
import com.lms.domain.schedule.service.ScheduleService;
import com.lms.security.Roles;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/schedule")
@RequiredArgsConstructor
@PreAuthorize(Roles.AUTHENTICATED)
public class ScheduleController {

    private final ScheduleService scheduleService;

    @GetMapping
    public ApiResponse<List<ScheduleDto>> getAllSchedules() {
        return ApiResponse.success(scheduleService.getAllSchedules());
    }

    @PostMapping
    @PreAuthorize(Roles.ADMIN_OR_TEACHER)
    public ApiResponse<ScheduleDto> createSchedule(@Valid @RequestBody CreateScheduleRequest request) {
        return ApiResponse.success(scheduleService.createSchedule(request));
    }

    @GetMapping("/{id}")
    public ApiResponse<ScheduleDto> getScheduleById(@PathVariable Integer id) {
        return ApiResponse.success(scheduleService.getScheduleById(id));
    }

    @GetMapping("/course/{courseId}")
    public ApiResponse<List<ScheduleDto>> getSchedulesByCourseId(@PathVariable Integer courseId) {
        return ApiResponse.success(scheduleService.getSchedulesByCourseId(courseId));
    }

    @PutMapping("/{id}")
    @PreAuthorize(Roles.ADMIN_OR_TEACHER)
    public ApiResponse<ScheduleDto> updateSchedule(@PathVariable Integer id, @Valid @RequestBody CreateScheduleRequest request) {
        return ApiResponse.success(scheduleService.updateSchedule(id, request));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize(Roles.ADMIN_OR_TEACHER)
    public ApiResponse<Void> deleteSchedule(@PathVariable Integer id) {
        scheduleService.deleteSchedule(id);
        return ApiResponse.success(null);
    }
}
