package com.lms.domain.assignment.controller;

import com.lms.common.dto.ApiResponse;
import com.lms.domain.assignment.dto.AssignmentDto;
import com.lms.domain.assignment.dto.CreateAssignmentRequest;
import com.lms.domain.assignment.service.AssignmentService;
import com.lms.security.Roles;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/assignments")
@RequiredArgsConstructor
@PreAuthorize(Roles.AUTHENTICATED)
public class AssignmentController {

    private final AssignmentService assignmentService;

    @GetMapping
    public ApiResponse<List<AssignmentDto>> getAllAssignments() {
        return ApiResponse.success(assignmentService.getAllAssignments());
    }

    @PostMapping
    @PreAuthorize(Roles.ADMIN_OR_TEACHER)
    public ApiResponse<AssignmentDto> createAssignment(@Valid @RequestBody CreateAssignmentRequest request) {
        return ApiResponse.success(assignmentService.createAssignment(request));
    }

    @GetMapping("/{id}")
    public ApiResponse<AssignmentDto> getAssignmentById(@PathVariable Integer id) {
        return ApiResponse.success(assignmentService.getAssignmentById(id));
    }

    @GetMapping("/course/{courseId}")
    public ApiResponse<List<AssignmentDto>> getAssignmentsByCourseId(@PathVariable Integer courseId) {
        return ApiResponse.success(assignmentService.getAssignmentsByCourseId(courseId));
    }

    @PutMapping("/{id}")
    @PreAuthorize(Roles.ADMIN_OR_TEACHER)
    public ApiResponse<AssignmentDto> updateAssignment(@PathVariable Integer id, @Valid @RequestBody CreateAssignmentRequest request) {
        return ApiResponse.success(assignmentService.updateAssignment(id, request));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize(Roles.ADMIN_OR_TEACHER)
    public ApiResponse<Void> deleteAssignment(@PathVariable Integer id) {
        assignmentService.deleteAssignment(id);
        return ApiResponse.success(null);
    }
}
