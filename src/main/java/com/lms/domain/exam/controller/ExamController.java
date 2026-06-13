package com.lms.domain.exam.controller;

import com.lms.common.dto.ApiResponse;
import com.lms.domain.exam.dto.CreateExamRequest;
import com.lms.domain.exam.dto.ExamDto;
import com.lms.domain.exam.dto.ExamSubmissionDto;
import com.lms.domain.exam.dto.GradeExamSubmissionRequest;
import com.lms.domain.exam.dto.SubmitExamRequest;
import com.lms.domain.exam.service.ExamAttachmentService;
import com.lms.domain.exam.service.ExamService;
import com.lms.domain.exam.service.ExamSubmissionService;
import com.lms.security.CustomUserDetails;
import com.lms.security.Roles;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.MediaType;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/exams")
@RequiredArgsConstructor
@PreAuthorize(Roles.AUTHENTICATED)
public class ExamController {

    private final ExamService examService;
    private final ExamSubmissionService examSubmissionService;
    private final ExamAttachmentService examAttachmentService;

    @GetMapping
    public ApiResponse<List<ExamDto>> getAllExams(@RequestParam(required = false) Integer courseId) {
        if (courseId != null) {
            return ApiResponse.success(examService.getExamsByCourseId(courseId));
        }
        return ApiResponse.success(examService.getAllExams());
    }

    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE)
    @PreAuthorize(Roles.ADMIN_OR_TEACHER)
    public ApiResponse<ExamDto> createExam(@Valid @RequestBody CreateExamRequest request) {
        return ApiResponse.success(examService.createExam(request));
    }

    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    @PreAuthorize(Roles.ADMIN_OR_TEACHER)
    public ApiResponse<ExamDto> createExamWithAttachments(
            @RequestParam Integer courseId,
            @RequestParam String name,
            @RequestParam(required = false) String description,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime date,
            @RequestParam Integer duration,
            @RequestParam(required = false) BigDecimal totalPoints,
            @RequestParam(required = false, name = "attachments") List<MultipartFile> attachments) {
        CreateExamRequest request = CreateExamRequest.builder()
                .courseId(courseId)
                .name(name)
                .description(description)
                .date(date)
                .duration(duration)
                .totalPoints(totalPoints)
                .build();

        ExamDto exam = examService.createExam(request);
        if (attachments != null) {
            attachments.stream()
                    .filter(file -> file != null && !file.isEmpty())
                    .forEach(file -> examAttachmentService.createAttachment(exam.getId(), file));
        }
        return ApiResponse.success(examService.getExamById(exam.getId()));
    }

    @GetMapping("/{id}")
    public ApiResponse<ExamDto> getExamById(@PathVariable Integer id) {
        return ApiResponse.success(examService.getExamById(id));
    }

    @GetMapping("/course/{courseId}")
    public ApiResponse<List<ExamDto>> getExamsByCourseId(@PathVariable Integer courseId) {
        return ApiResponse.success(examService.getExamsByCourseId(courseId));
    }

    @GetMapping("/{id}/submissions")
    @PreAuthorize(Roles.ADMIN_OR_TEACHER)
    public ApiResponse<List<ExamSubmissionDto>> getExamSubmissions(@PathVariable Integer id) {
        return ApiResponse.success(examSubmissionService.getExamSubmissionsByExamId(id));
    }

    @GetMapping("/{id}/result")
    public ApiResponse<ExamSubmissionDto> getExamResult(
            @PathVariable Integer id,
            @AuthenticationPrincipal CustomUserDetails userDetails) {
        return ApiResponse.success(examSubmissionService.getExamResult(id, userDetails.getUser().getId()));
    }

    @PostMapping("/{id}/submit")
    public ApiResponse<ExamSubmissionDto> submitExam(
            @PathVariable Integer id,
            @Valid @RequestBody SubmitExamRequest request,
            @AuthenticationPrincipal CustomUserDetails userDetails) {
        return ApiResponse.success(examSubmissionService.submitExam(id, request, userDetails.getUser().getId()));
    }

    @PutMapping("/{id}/grade")
    @PreAuthorize(Roles.ADMIN_OR_TEACHER)
    public ApiResponse<ExamSubmissionDto> gradeExamSubmission(
            @PathVariable Integer id,
            @Valid @RequestBody GradeExamSubmissionRequest request) {
        return ApiResponse.success(examSubmissionService.gradeExamSubmission(id, request));
    }

    @PutMapping("/{id}")
    @PreAuthorize(Roles.ADMIN_OR_TEACHER)
    public ApiResponse<ExamDto> updateExam(@PathVariable Integer id, @Valid @RequestBody CreateExamRequest request) {
        return ApiResponse.success(examService.updateExam(id, request));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize(Roles.ADMIN_OR_TEACHER)
    public ApiResponse<Void> deleteExam(@PathVariable Integer id) {
        examService.deleteExam(id);
        return ApiResponse.success(null);
    }
}
