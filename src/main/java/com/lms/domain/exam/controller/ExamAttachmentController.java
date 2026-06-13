package com.lms.domain.exam.controller;

import com.lms.common.dto.ApiResponse;
import com.lms.domain.exam.dto.ExamAttachmentDto;
import com.lms.domain.exam.service.ExamAttachmentService;
import com.lms.security.Roles;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("/api/exam-attachments")
@RequiredArgsConstructor
@PreAuthorize(Roles.AUTHENTICATED)
public class ExamAttachmentController {

    private final ExamAttachmentService examAttachmentService;

    @PostMapping
    @PreAuthorize(Roles.ADMIN_OR_TEACHER)
    public ApiResponse<ExamAttachmentDto> createAttachment(
            @RequestParam Integer examId,
            @RequestParam("file") MultipartFile file) {
        return ApiResponse.success(examAttachmentService.createAttachment(examId, file));
    }

    @GetMapping("/{id}")
    public ApiResponse<ExamAttachmentDto> getAttachmentById(@PathVariable Integer id) {
        return ApiResponse.success(examAttachmentService.getAttachmentById(id));
    }

    @GetMapping("/exam/{examId}")
    public ApiResponse<List<ExamAttachmentDto>> getAttachmentsByExamId(@PathVariable Integer examId) {
        return ApiResponse.success(examAttachmentService.getAttachmentsByExamId(examId));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize(Roles.ADMIN_OR_TEACHER)
    public ApiResponse<Void> deleteAttachment(@PathVariable Integer id) {
        examAttachmentService.deleteAttachment(id);
        return ApiResponse.success(null);
    }
}
