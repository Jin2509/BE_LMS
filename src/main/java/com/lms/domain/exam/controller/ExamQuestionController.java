package com.lms.domain.exam.controller;

import com.lms.common.dto.ApiResponse;
import com.lms.domain.exam.dto.CreateExamQuestionRequest;
import com.lms.domain.exam.dto.ExamQuestionDto;
import com.lms.domain.exam.service.ExamQuestionService;
import com.lms.security.Roles;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/exam-questions")
@RequiredArgsConstructor
@PreAuthorize(Roles.AUTHENTICATED)
public class ExamQuestionController {

    private final ExamQuestionService examQuestionService;

    @PostMapping
    @PreAuthorize(Roles.ADMIN_OR_TEACHER)
    public ApiResponse<ExamQuestionDto> createExamQuestion(@Valid @RequestBody CreateExamQuestionRequest request) {
        return ApiResponse.success(examQuestionService.createExamQuestion(request));
    }

    @GetMapping("/{id}")
    public ApiResponse<ExamQuestionDto> getExamQuestionById(@PathVariable Integer id) {
        return ApiResponse.success(examQuestionService.getExamQuestionById(id));
    }

    @GetMapping("/exam/{examId}")
    public ApiResponse<List<ExamQuestionDto>> getExamQuestionsByExamId(@PathVariable Integer examId) {
        return ApiResponse.success(examQuestionService.getExamQuestionsByExamId(examId));
    }

    @PutMapping("/{id}")
    @PreAuthorize(Roles.ADMIN_OR_TEACHER)
    public ApiResponse<ExamQuestionDto> updateExamQuestion(@PathVariable Integer id, @Valid @RequestBody CreateExamQuestionRequest request) {
        return ApiResponse.success(examQuestionService.updateExamQuestion(id, request));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize(Roles.ADMIN_OR_TEACHER)
    public ApiResponse<Void> deleteExamQuestion(@PathVariable Integer id) {
        examQuestionService.deleteExamQuestion(id);
        return ApiResponse.success(null);
    }
}
