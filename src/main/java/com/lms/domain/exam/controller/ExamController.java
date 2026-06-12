package com.lms.domain.exam.controller;

import com.lms.common.dto.ApiResponse;
import com.lms.domain.exam.dto.CreateExamRequest;
import com.lms.domain.exam.dto.ExamDto;
import com.lms.domain.exam.service.ExamService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/exams")
@RequiredArgsConstructor
public class ExamController {

    private final ExamService examService;

    @PostMapping
    public ApiResponse<ExamDto> createExam(@Valid @RequestBody CreateExamRequest request) {
        return ApiResponse.success(examService.createExam(request));
    }

    @GetMapping("/{id}")
    public ApiResponse<ExamDto> getExamById(@PathVariable Integer id) {
        return ApiResponse.success(examService.getExamById(id));
    }

    @GetMapping("/course/{courseId}")
    public ApiResponse<List<ExamDto>> getExamsByCourseId(@PathVariable Integer courseId) {
        return ApiResponse.success(examService.getExamsByCourseId(courseId));
    }

    @PutMapping("/{id}")
    public ApiResponse<ExamDto> updateExam(@PathVariable Integer id, @Valid @RequestBody CreateExamRequest request) {
        return ApiResponse.success(examService.updateExam(id, request));
    }

    @DeleteMapping("/{id}")
    public ApiResponse<Void> deleteExam(@PathVariable Integer id) {
        examService.deleteExam(id);
        return ApiResponse.success(null);
    }
}
