package com.lms.domain.assignment.controller;

import com.lms.common.dto.ApiResponse;
import com.lms.domain.assignment.dto.SubmissionDto;
import com.lms.domain.assignment.service.SubmissionService;
import com.lms.security.CustomUserDetails;
import com.lms.security.Roles;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/grades")
@RequiredArgsConstructor
@PreAuthorize(Roles.AUTHENTICATED)
public class GradeController {

    private final SubmissionService submissionService;

    @GetMapping("/me")
    public ApiResponse<List<SubmissionDto>> getMyGrades(@AuthenticationPrincipal CustomUserDetails userDetails) {
        return ApiResponse.success(submissionService.getSubmissionsByStudentId(userDetails.getUser().getId()));
    }
}
