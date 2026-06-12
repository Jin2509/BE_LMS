package com.lms.domain.course.controller;

import com.lms.common.dto.ApiResponse;
import com.lms.domain.course.dto.CourseChapterDto;
import com.lms.domain.course.dto.CreateCourseChapterRequest;
import com.lms.domain.course.service.CourseChapterService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/course-chapters")
@RequiredArgsConstructor
public class CourseChapterController {

    private final CourseChapterService courseChapterService;

    @PostMapping
    public ApiResponse<CourseChapterDto> createCourseChapter(@Valid @RequestBody CreateCourseChapterRequest request) {
        return ApiResponse.success(courseChapterService.createCourseChapter(request));
    }

    @GetMapping("/{id}")
    public ApiResponse<CourseChapterDto> getCourseChapterById(@PathVariable Integer id) {
        return ApiResponse.success(courseChapterService.getCourseChapterById(id));
    }

    @GetMapping("/course/{courseId}")
    public ApiResponse<List<CourseChapterDto>> getCourseChaptersByCourseId(@PathVariable Integer courseId) {
        return ApiResponse.success(courseChapterService.getCourseChaptersByCourseId(courseId));
    }

    @PutMapping("/{id}")
    public ApiResponse<CourseChapterDto> updateCourseChapter(@PathVariable Integer id, @Valid @RequestBody CreateCourseChapterRequest request) {
        return ApiResponse.success(courseChapterService.updateCourseChapter(id, request));
    }

    @DeleteMapping("/{id}")
    public ApiResponse<Void> deleteCourseChapter(@PathVariable Integer id) {
        courseChapterService.deleteCourseChapter(id);
        return ApiResponse.success(null);
    }
}
