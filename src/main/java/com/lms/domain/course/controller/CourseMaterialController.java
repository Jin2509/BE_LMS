package com.lms.domain.course.controller;

import com.lms.common.dto.ApiResponse;
import com.lms.domain.course.dto.CourseMaterialDto;
import com.lms.domain.course.dto.CreateCourseMaterialRequest;
import com.lms.domain.course.service.CourseMaterialService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("/api/course-materials")
@RequiredArgsConstructor
public class CourseMaterialController {

    private final CourseMaterialService courseMaterialService;

    @PostMapping
    public ApiResponse<CourseMaterialDto> createCourseMaterial(@Valid @RequestBody CreateCourseMaterialRequest request) {
        return ApiResponse.success(courseMaterialService.createCourseMaterial(request));
    }

    @PostMapping("/upload")
    public ApiResponse<CourseMaterialDto> createCourseMaterialWithFile(
            @RequestParam Integer chapterId,
            @RequestParam(required = false) String name,
            @RequestParam String type,
            @RequestParam("file") MultipartFile file) {
        return ApiResponse.success(courseMaterialService.createCourseMaterialWithFile(chapterId, name, type, file));
    }

    @GetMapping("/{id}")
    public ApiResponse<CourseMaterialDto> getCourseMaterialById(@PathVariable Integer id) {
        return ApiResponse.success(courseMaterialService.getCourseMaterialById(id));
    }

    @GetMapping("/chapter/{chapterId}")
    public ApiResponse<List<CourseMaterialDto>> getCourseMaterialsByChapterId(@PathVariable Integer chapterId) {
        return ApiResponse.success(courseMaterialService.getCourseMaterialsByChapterId(chapterId));
    }

    @PutMapping("/{id}")
    public ApiResponse<CourseMaterialDto> updateCourseMaterial(@PathVariable Integer id, @Valid @RequestBody CreateCourseMaterialRequest request) {
        return ApiResponse.success(courseMaterialService.updateCourseMaterial(id, request));
    }

    @DeleteMapping("/{id}")
    public ApiResponse<Void> deleteCourseMaterial(@PathVariable Integer id) {
        courseMaterialService.deleteCourseMaterial(id);
        return ApiResponse.success(null);
    }
}
