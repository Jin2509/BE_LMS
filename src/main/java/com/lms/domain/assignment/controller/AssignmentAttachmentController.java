package com.lms.domain.assignment.controller;

import com.lms.common.dto.ApiResponse;
import com.lms.domain.assignment.dto.AssignmentAttachmentDto;
import com.lms.domain.assignment.service.AssignmentAttachmentService;
import com.lms.security.Roles;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("/api/assignment-attachments")
@RequiredArgsConstructor
@PreAuthorize(Roles.AUTHENTICATED)
public class AssignmentAttachmentController {

    private final AssignmentAttachmentService assignmentAttachmentService;

    @PostMapping
    @PreAuthorize(Roles.ADMIN_OR_TEACHER)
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
    @PreAuthorize(Roles.ADMIN_OR_TEACHER)
    public ApiResponse<Void> deleteAttachment(@PathVariable Integer id) {
        assignmentAttachmentService.deleteAttachment(id);
        return ApiResponse.success(null);
    }
}
