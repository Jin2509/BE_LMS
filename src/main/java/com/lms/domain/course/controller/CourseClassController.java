package com.lms.domain.course.controller;

import com.lms.common.dto.ApiResponse;
import com.lms.domain.course.dto.CourseClassDto;
import com.lms.domain.course.dto.CreateCourseClassRequest;
import com.lms.domain.course.service.CourseClassService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/classes")
@RequiredArgsConstructor
public class CourseClassController {

    private final CourseClassService courseClassService;

    @PostMapping
    public ApiResponse<CourseClassDto> createCourseClass(@Valid @RequestBody CreateCourseClassRequest request) {
        return ApiResponse.success(courseClassService.createCourseClass(request));
    }

    @GetMapping("/{id}")
    public ApiResponse<CourseClassDto> getCourseClassById(@PathVariable Integer id) {
        return ApiResponse.success(courseClassService.getCourseClassById(id));
    }

    @GetMapping
    public ApiResponse<List<CourseClassDto>> getAllCourseClasses() {
        return ApiResponse.success(courseClassService.getAllCourseClasses());
    }

    @PutMapping("/{id}")
    public ApiResponse<CourseClassDto> updateCourseClass(@PathVariable Integer id, @Valid @RequestBody CreateCourseClassRequest request) {
        return ApiResponse.success(courseClassService.updateCourseClass(id, request));
    }

    @DeleteMapping("/{id}")
    public ApiResponse<Void> deleteCourseClass(@PathVariable Integer id) {
        courseClassService.deleteCourseClass(id);
        return ApiResponse.success(null);
    }
}
