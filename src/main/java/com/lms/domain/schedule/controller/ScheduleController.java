package com.lms.domain.schedule.controller;

import com.lms.common.dto.ApiResponse;
import com.lms.domain.schedule.dto.CreateScheduleRequest;
import com.lms.domain.schedule.dto.ScheduleDto;
import com.lms.domain.schedule.service.ScheduleService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/schedules")
@RequiredArgsConstructor
public class ScheduleController {

    private final ScheduleService scheduleService;

    @PostMapping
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
    public ApiResponse<ScheduleDto> updateSchedule(@PathVariable Integer id, @Valid @RequestBody CreateScheduleRequest request) {
        return ApiResponse.success(scheduleService.updateSchedule(id, request));
    }

    @DeleteMapping("/{id}")
    public ApiResponse<Void> deleteSchedule(@PathVariable Integer id) {
        scheduleService.deleteSchedule(id);
        return ApiResponse.success(null);
    }
}
