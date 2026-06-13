package com.lms.domain.grade.controller;

import com.lms.common.dto.ApiResponse;
import com.lms.domain.grade.dto.CourseGrade;
import com.lms.domain.grade.dto.StudentGradeUpdate;
import com.lms.domain.grade.dto.UserGrade;
import com.lms.domain.grade.service.GradeService;
import com.lms.security.CustomUserDetails;
import com.lms.security.Roles;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/grades")
@RequiredArgsConstructor
@PreAuthorize(Roles.AUTHENTICATED)
public class GradeController {

    private final GradeService gradeService;

    @GetMapping("/me")
    public ApiResponse<List<UserGrade>> getMyGrades(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @RequestParam(required = false) String query,
            @RequestParam(required = false) String type) {
        return ApiResponse.success(gradeService.getMyGrades(userDetails.getUser().getId(), query, type));
    }

    @GetMapping("/class/{classId}")
    @PreAuthorize(Roles.ADMIN_OR_TEACHER)
    public ApiResponse<List<CourseGrade>> getGradesByClass(@PathVariable Integer classId) {
        return ApiResponse.success(gradeService.getGradesByClass(classId));
    }

    @PatchMapping("/class/{classId}")
    @PreAuthorize(Roles.ADMIN_OR_TEACHER)
    public ApiResponse<Void> updateGrade(
            @PathVariable Integer classId,
            @Valid @RequestBody StudentGradeUpdate update) {
        gradeService.updateGrade(classId, update);
        return ApiResponse.success(null);
    }
}

