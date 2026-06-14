package com.lms.domain.course.controller;

import com.lms.common.dto.ApiResponse;
import com.lms.domain.course.dto.ClassMemberDto;
import com.lms.domain.course.dto.CourseClassDto;
import com.lms.domain.course.dto.CreateCourseClassRequest;
import com.lms.domain.course.dto.EnrollStudentRequest;
import com.lms.domain.course.service.CourseClassService;
import com.lms.security.Roles;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/classes")
@RequiredArgsConstructor
@PreAuthorize(Roles.AUTHENTICATED)
public class CourseClassController {

    private final CourseClassService courseClassService;

    @PostMapping
    @PreAuthorize(Roles.ADMIN_OR_TEACHER)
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
    @PreAuthorize(Roles.ADMIN_OR_TEACHER)
    public ApiResponse<CourseClassDto> updateCourseClass(@PathVariable Integer id, @Valid @RequestBody CreateCourseClassRequest request) {
        return ApiResponse.success(courseClassService.updateCourseClass(id, request));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize(Roles.ADMIN_OR_TEACHER)
    public ApiResponse<Void> deleteCourseClass(@PathVariable Integer id) {
        courseClassService.deleteCourseClass(id);
        return ApiResponse.success(null);
    }

    @GetMapping("/{id}/members")
    public ApiResponse<List<ClassMemberDto>> getClassMembers(@PathVariable Integer id) {
        return ApiResponse.success(courseClassService.getClassMembers(id));
    }

    @GetMapping("/{id}/students")
    public ApiResponse<List<ClassMemberDto>> getClassStudents(@PathVariable Integer id) {
        return ApiResponse.success(courseClassService.getClassMembers(id));
    }

    @PostMapping("/{id}/enroll")
    @PreAuthorize(Roles.ADMIN_OR_TEACHER)
    public ApiResponse<ClassMemberDto> enrollStudent(
            @PathVariable Integer id,
            @RequestBody EnrollStudentRequest request) {
        if (request.getStudentId() != null) {
            return ApiResponse.success(courseClassService.enrollStudent(id, request.getStudentId()));
        }
        return ApiResponse.success(courseClassService.enrollStudent(id, request.getCodeId()));
    }

    @PostMapping("/{id}/students/{studentId}")
    @PreAuthorize(Roles.ADMIN_OR_TEACHER)
    public ApiResponse<ClassMemberDto> enrollStudentByPath(
            @PathVariable Integer id,
            @PathVariable Integer studentId) {
        return ApiResponse.success(courseClassService.enrollStudent(id, studentId));
    }

    @DeleteMapping("/{id}/students/{studentId}")
    @PreAuthorize(Roles.ADMIN_OR_TEACHER)
    public ApiResponse<Void> removeStudent(
            @PathVariable Integer id,
            @PathVariable Integer studentId) {
        courseClassService.removeStudent(id, studentId);
        return ApiResponse.success(null);
    }

    @PostMapping("/{id}/members/import")
    @PreAuthorize(Roles.ADMIN_OR_TEACHER)
    public ApiResponse<List<ClassMemberDto>> importClassMembers(
            @PathVariable Integer id,
            @RequestParam("file") MultipartFile file) {
        return ApiResponse.success(courseClassService.importClassMembers(id, file));
    }
}
