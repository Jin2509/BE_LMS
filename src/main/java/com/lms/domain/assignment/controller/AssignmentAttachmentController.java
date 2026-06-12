package com.lms.domain.assignment.controller;

import com.lms.common.dto.ApiResponse;
import com.lms.domain.assignment.dto.AssignmentAttachmentDto;
import com.lms.domain.assignment.service.AssignmentAttachmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("/api/assignment-attachments")
@RequiredArgsConstructor
public class AssignmentAttachmentController {

    private final AssignmentAttachmentService assignmentAttachmentService;

    @PostMapping
    public ApiResponse<AssignmentAttachmentDto> createAttachment(
            @RequestParam Integer assignmentId,
            @RequestParam("file") MultipartFile file) {
        return ApiResponse.success(assignmentAttachmentService.createAttachment(assignmentId, file));
    }

    @GetMapping("/{id}")
    public ApiResponse<AssignmentAttachmentDto> getAttachmentById(@PathVariable Integer id) {
        return ApiResponse.success(assignmentAttachmentService.getAttachmentById(id));
    }

    @GetMapping("/assignment/{assignmentId}")
    public ApiResponse<List<AssignmentAttachmentDto>> getAttachmentsByAssignmentId(@PathVariable Integer assignmentId) {
        return ApiResponse.success(assignmentAttachmentService.getAttachmentsByAssignmentId(assignmentId));
    }

    @DeleteMapping("/{id}")
    public ApiResponse<Void> deleteAttachment(@PathVariable Integer id) {
        assignmentAttachmentService.deleteAttachment(id);
        return ApiResponse.success(null);
    }
}
