package com.lms.domain.assignment.controller;

import com.lms.common.dto.ApiResponse;
import com.lms.domain.assignment.dto.CreateSubmissionRequest;
import com.lms.domain.assignment.dto.GradeSubmissionRequest;
import com.lms.domain.assignment.dto.SubmissionDto;
import com.lms.domain.assignment.service.SubmissionService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("/api/submissions")
@RequiredArgsConstructor
public class SubmissionController {

    private final SubmissionService submissionService;

    @PostMapping
    public ApiResponse<SubmissionDto> createSubmission(@Valid @RequestBody CreateSubmissionRequest request, @RequestParam Integer studentId) {
        return ApiResponse.success(submissionService.createSubmission(request, studentId));
    }

    @PostMapping("/upload")
    public ApiResponse<SubmissionDto> createSubmissionWithFile(
            @RequestParam Integer assignmentId,
            @RequestParam Integer studentId,
            @RequestParam(required = false) String note,
            @RequestParam("file") MultipartFile file) {
        return ApiResponse.success(submissionService.createSubmissionWithFile(assignmentId, studentId, note, file));
    }

    @GetMapping("/{id}")
    public ApiResponse<SubmissionDto> getSubmissionById(@PathVariable Integer id) {
        return ApiResponse.success(submissionService.getSubmissionById(id));
    }

    @GetMapping("/assignment/{assignmentId}")
    public ApiResponse<List<SubmissionDto>> getSubmissionsByAssignmentId(@PathVariable Integer assignmentId) {
        return ApiResponse.success(submissionService.getSubmissionsByAssignmentId(assignmentId));
    }

    @PutMapping("/{id}/grade")
    public ApiResponse<SubmissionDto> gradeSubmission(@PathVariable Integer id, @Valid @RequestBody GradeSubmissionRequest request) {
        return ApiResponse.success(submissionService.gradeSubmission(id, request));
    }

    @DeleteMapping("/{id}")
    public ApiResponse<Void> deleteSubmission(@PathVariable Integer id) {
        submissionService.deleteSubmission(id);
        return ApiResponse.success(null);
    }
}
