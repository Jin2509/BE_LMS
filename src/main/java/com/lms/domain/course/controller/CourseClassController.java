package com.lms.domain.course.controller;

import com.lms.domain.course.dto.ClassMemberDto;
import com.lms.domain.course.dto.CourseClassDto;
import com.lms.domain.course.dto.CreateCourseClassRequest;
import com.lms.domain.course.dto.EnrollStudentRequest;
import com.lms.domain.course.service.CourseClassService;
import com.lms.security.Roles;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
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
    public ResponseEntity<CourseClassDto> createCourseClass(@Valid @RequestBody CreateCourseClassRequest request) {
        return ResponseEntity.ok(courseClassService.createCourseClass(request));
    }

    @GetMapping("/{id}")
    public ResponseEntity<CourseClassDto> getCourseClassById(@PathVariable Integer id) {
        return ResponseEntity.ok(courseClassService.getCourseClassById(id));
    }

    @GetMapping
    public ResponseEntity<List<CourseClassDto>> getAllCourseClasses() {
        return ResponseEntity.ok(courseClassService.getAllCourseClasses());
    }

    @PutMapping("/{id}")
    @PreAuthorize(Roles.ADMIN_OR_TEACHER)
    public ResponseEntity<CourseClassDto> updateCourseClass(@PathVariable Integer id, @Valid @RequestBody CreateCourseClassRequest request) {
        return ResponseEntity.ok(courseClassService.updateCourseClass(id, request));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize(Roles.ADMIN_OR_TEACHER)
    public ResponseEntity<Map<String, String>> deleteCourseClass(@PathVariable Integer id) {
        courseClassService.deleteCourseClass(id);
        return ResponseEntity.ok(Map.of("message", "Xóa lớp học thành công"));
    }

    @GetMapping("/{id}/members")
    public ResponseEntity<List<ClassMemberDto>> getClassMembers(@PathVariable Integer id) {
        return ResponseEntity.ok(courseClassService.getClassMembers(id));
    }

    @GetMapping("/{id}/students")
    public ResponseEntity<List<ClassMemberDto>> getClassStudents(@PathVariable Integer id) {
        return ResponseEntity.ok(courseClassService.getClassMembers(id));
    }

    @PostMapping("/{id}/enroll")
    @PreAuthorize(Roles.ADMIN_OR_TEACHER)
    public ResponseEntity<ClassMemberDto> enrollStudent(
            @PathVariable Integer id,
            @RequestBody EnrollStudentRequest request) {
        if (request.getStudentId() != null) {
            return ResponseEntity.ok(courseClassService.enrollStudent(id, request.getStudentId()));
        }
        return ResponseEntity.ok(courseClassService.enrollStudent(id, request.getCodeId()));
    }

    @PostMapping("/{id}/students/{studentId}")
    @PreAuthorize(Roles.ADMIN_OR_TEACHER)
    public ResponseEntity<ClassMemberDto> enrollStudentByPath(
            @PathVariable Integer id,
            @PathVariable Integer studentId) {
        return ResponseEntity.ok(courseClassService.enrollStudent(id, studentId));
    }

    @DeleteMapping("/{id}/students/{studentId}")
    @PreAuthorize(Roles.ADMIN_OR_TEACHER)
    public ResponseEntity<Map<String, String>> removeStudent(
            @PathVariable Integer id,
            @PathVariable Integer studentId) {
        courseClassService.removeStudent(id, studentId);
        return ResponseEntity.ok(Map.of("message", "Xóa sinh viên khỏi lớp thành công"));
    }

    @PostMapping("/{id}/members/import")
    @PreAuthorize(Roles.ADMIN_OR_TEACHER)
    public ResponseEntity<List<ClassMemberDto>> importClassMembers(
            @PathVariable Integer id,
            @RequestParam("file") MultipartFile file) {
        return ResponseEntity.ok(courseClassService.importClassMembers(id, file));
    }
}
