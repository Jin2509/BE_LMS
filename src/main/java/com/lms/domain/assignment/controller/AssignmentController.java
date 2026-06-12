package com.lms.domain.assignment.controller;

import com.lms.common.dto.ApiResponse;
import com.lms.domain.assignment.dto.AssignmentDto;
import com.lms.domain.assignment.dto.CreateAssignmentRequest;
import com.lms.domain.assignment.service.AssignmentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/assignments")
@RequiredArgsConstructor
public class AssignmentController {

    private final AssignmentService assignmentService;

    @PostMapping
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
    public ApiResponse<AssignmentDto> updateAssignment(@PathVariable Integer id, @Valid @RequestBody CreateAssignmentRequest request) {
        return ApiResponse.success(assignmentService.updateAssignment(id, request));
    }

    @DeleteMapping("/{id}")
    public ApiResponse<Void> deleteAssignment(@PathVariable Integer id) {
        assignmentService.deleteAssignment(id);
        return ApiResponse.success(null);
    }
}
