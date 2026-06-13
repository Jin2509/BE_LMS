package com.lms.domain.assignment.controller;

import com.lms.common.dto.ApiResponse;
import com.lms.domain.assignment.dto.AssignmentDto;
import com.lms.domain.assignment.dto.CreateAssignmentRequest;
import com.lms.domain.assignment.service.AssignmentAttachmentService;
import com.lms.domain.assignment.service.AssignmentService;
import com.lms.security.Roles;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.MediaType;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/assignments")
@RequiredArgsConstructor
@PreAuthorize(Roles.AUTHENTICATED)
public class AssignmentController {

    private final AssignmentService assignmentService;
    private final AssignmentAttachmentService assignmentAttachmentService;

    @GetMapping
    public ApiResponse<List<AssignmentDto>> getAllAssignments() {
        return ApiResponse.success(assignmentService.getAllAssignments());
    }

    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE)
    @PreAuthorize(Roles.ADMIN_OR_TEACHER)
    public ApiResponse<AssignmentDto> createAssignment(@Valid @RequestBody CreateAssignmentRequest request) {
        return ApiResponse.success(assignmentService.createAssignment(request));
    }

    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    @PreAuthorize(Roles.ADMIN_OR_TEACHER)
    public ApiResponse<AssignmentDto> createAssignmentWithAttachments(
            @RequestParam Integer courseId,
            @RequestParam String name,
            @RequestParam(required = false) String description,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime dueDate,
            @RequestParam(required = false) BigDecimal maxScore,
            @RequestParam(required = false, name = "attachments") List<MultipartFile> attachments) {
        CreateAssignmentRequest request = CreateAssignmentRequest.builder()
                .courseId(courseId)
                .name(name)
                .description(description)
                .dueDate(dueDate)
                .maxScore(maxScore)
                .build();

        AssignmentDto assignment = assignmentService.createAssignment(request);
        if (attachments != null) {
            attachments.stream()
                    .filter(file -> file != null && !file.isEmpty())
                    .forEach(file -> assignmentAttachmentService.createAttachment(assignment.getId(), file));
        }
        return ApiResponse.success(assignmentService.getAssignmentById(assignment.getId()));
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
    @PreAuthorize(Roles.ADMIN_OR_TEACHER)
    public ApiResponse<AssignmentDto> updateAssignment(@PathVariable Integer id, @Valid @RequestBody CreateAssignmentRequest request) {
        return ApiResponse.success(assignmentService.updateAssignment(id, request));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize(Roles.ADMIN_OR_TEACHER)
    public ApiResponse<Void> deleteAssignment(@PathVariable Integer id) {
        assignmentService.deleteAssignment(id);
        return ApiResponse.success(null);
    }
}
