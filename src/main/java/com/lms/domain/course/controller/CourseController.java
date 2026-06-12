package com.lms.domain.course.controller;

import com.lms.common.dto.ApiResponse;
import com.lms.domain.course.dto.CourseDto;
import com.lms.domain.course.dto.CreateCourseRequest;
import com.lms.domain.course.service.CourseService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/courses")
@RequiredArgsConstructor
public class CourseController {

    private final CourseService courseService;

    @PostMapping
    public ApiResponse<CourseDto> createCourse(@Valid @RequestBody CreateCourseRequest request) {
        return ApiResponse.success(courseService.createCourse(request));
    }

    @GetMapping("/{id}")
    public ApiResponse<CourseDto> getCourseById(@PathVariable Long id) {
        return ApiResponse.success(courseService.getCourseById(id));
    }

    @GetMapping
    public ApiResponse<List<CourseDto>> getAllCourses() {
        return ApiResponse.success(courseService.getAllCourses());
    }

    @GetMapping("/class/{classId}")
    public ApiResponse<List<CourseDto>> getCoursesByClassId(@PathVariable Long classId) {
        return ApiResponse.success(courseService.getCoursesByClassId(classId));
    }

    @PutMapping("/{id}")
    public ApiResponse<CourseDto> updateCourse(@PathVariable Long id, @Valid @RequestBody CreateCourseRequest request) {
        return ApiResponse.success(courseService.updateCourse(id, request));
    }

    @DeleteMapping("/{id}")
    public ApiResponse<Void> deleteCourse(@PathVariable Long id) {
        courseService.deleteCourse(id);
        return ApiResponse.success(null);
    }
}
