package com.lms.domain.exam.controller;

import com.lms.common.dto.ApiResponse;
import com.lms.domain.exam.dto.CreateExamSubmissionRequest;
import com.lms.domain.exam.dto.ExamSubmissionDto;
import com.lms.domain.exam.service.ExamSubmissionService;
import com.lms.security.Roles;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/exam-submissions")
@RequiredArgsConstructor
@PreAuthorize(Roles.AUTHENTICATED)
public class ExamSubmissionController {

    private final ExamSubmissionService examSubmissionService;

    @PostMapping
    public ApiResponse<ExamSubmissionDto> createExamSubmission(@Valid @RequestBody CreateExamSubmissionRequest request, @RequestParam Integer studentId) {
        return ApiResponse.success(examSubmissionService.createExamSubmission(request, studentId));
    }

    @GetMapping("/{id}")
    public ApiResponse<ExamSubmissionDto> getExamSubmissionById(@PathVariable Integer id) {
        return ApiResponse.success(examSubmissionService.getExamSubmissionById(id));
    }

    @GetMapping("/exam/{examId}")
    public ApiResponse<List<ExamSubmissionDto>> getExamSubmissionsByExamId(@PathVariable Integer examId) {
        return ApiResponse.success(examSubmissionService.getExamSubmissionsByExamId(examId));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize(Roles.ADMIN_OR_TEACHER)
    public ApiResponse<Void> deleteExamSubmission(@PathVariable Integer id) {
        examSubmissionService.deleteExamSubmission(id);
        return ApiResponse.success(null);
    }
}
