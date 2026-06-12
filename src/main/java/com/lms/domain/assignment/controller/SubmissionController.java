package com.lms.domain.assignment.controller;

import com.lms.common.dto.ApiResponse;
import com.lms.domain.assignment.dto.CreateSubmissionRequest;
import com.lms.domain.assignment.dto.GradeSubmissionRequest;
import com.lms.domain.assignment.dto.SubmissionDto;
import com.lms.domain.assignment.service.SubmissionService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/submissions")
@RequiredArgsConstructor
public class SubmissionController {

    private final SubmissionService submissionService;

    @PostMapping
    public ApiResponse<SubmissionDto> createSubmission(@Valid @RequestBody CreateSubmissionRequest request, @RequestParam Long studentId) {
        return ApiResponse.success(submissionService.createSubmission(request, studentId));
    }

    @GetMapping("/{id}")
    public ApiResponse<SubmissionDto> getSubmissionById(@PathVariable Long id) {
        return ApiResponse.success(submissionService.getSubmissionById(id));
    }

    @GetMapping("/assignment/{assignmentId}")
    public ApiResponse<List<SubmissionDto>> getSubmissionsByAssignmentId(@PathVariable Long assignmentId) {
        return ApiResponse.success(submissionService.getSubmissionsByAssignmentId(assignmentId));
    }

    @PutMapping("/{id}/grade")
    public ApiResponse<SubmissionDto> gradeSubmission(@PathVariable Long id, @Valid @RequestBody GradeSubmissionRequest request) {
        return ApiResponse.success(submissionService.gradeSubmission(id, request));
    }

    @DeleteMapping("/{id}")
    public ApiResponse<Void> deleteSubmission(@PathVariable Long id) {
        submissionService.deleteSubmission(id);
        return ApiResponse.success(null);
    }
}
