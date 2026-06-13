package com.lms.domain.course.controller;

import com.lms.common.dto.ApiResponse;
import com.lms.domain.course.dto.CourseChapterDto;
import com.lms.domain.course.dto.CourseDto;
import com.lms.domain.course.dto.CourseMaterialDto;
import com.lms.domain.course.dto.CreateCourseChapterRequest;
import com.lms.domain.course.dto.CreateCourseRequest;
import com.lms.domain.course.service.CourseChapterService;
import com.lms.domain.course.service.CourseMaterialService;
import com.lms.domain.course.service.CourseService;
import com.lms.security.Roles;
import jakarta.validation.Valid;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("/api/courses")
@RequiredArgsConstructor
@PreAuthorize(Roles.AUTHENTICATED)
public class CourseController {

    private final CourseService courseService;
    private final CourseChapterService courseChapterService;
    private final CourseMaterialService courseMaterialService;

    @PostMapping
    @PreAuthorize(Roles.ADMIN_OR_TEACHER)
    public ApiResponse<CourseDto> createCourse(@Valid @RequestBody CreateCourseRequest request) {
        return ApiResponse.success(courseService.createCourse(request));
    }

    @GetMapping("/{id}")
    public ApiResponse<CourseDto> getCourseById(@PathVariable Integer id) {
        return ApiResponse.success(courseService.getCourseById(id));
    }

    @GetMapping
    public ApiResponse<List<CourseDto>> getAllCourses() {
        return ApiResponse.success(courseService.getAllCourses());
    }

    @GetMapping("/class/{classId}")
    public ApiResponse<List<CourseDto>> getCoursesByClassId(@PathVariable Integer classId) {
        return ApiResponse.success(courseService.getCoursesByClassId(classId));
    }

    @PutMapping("/{id}")
    @PreAuthorize(Roles.ADMIN_OR_TEACHER)
    public ApiResponse<CourseDto> updateCourse(@PathVariable Integer id, @Valid @RequestBody CreateCourseRequest request) {
        return ApiResponse.success(courseService.updateCourse(id, request));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize(Roles.ADMIN_OR_TEACHER)
    public ApiResponse<Void> deleteCourse(@PathVariable Integer id) {
        courseService.deleteCourse(id);
        return ApiResponse.success(null);
    }

    // Chapter endpoints for frontend
    @PostMapping("/{courseId}/chapters")
    @PreAuthorize(Roles.ADMIN_OR_TEACHER)
    public ApiResponse<CourseChapterDto> createChapter(
            @PathVariable Integer courseId,
            @RequestBody CreateChapterRequest request) {
        CreateCourseChapterRequest createRequest = new CreateCourseChapterRequest();
        createRequest.setCourseId(courseId);
        createRequest.setName(request.getName());
        return ApiResponse.success(courseChapterService.createCourseChapter(createRequest));
    }

    // Material endpoints for frontend
    @PostMapping("/{courseId}/chapters/{chapterId}/materials")
    @PreAuthorize(Roles.ADMIN_OR_TEACHER)
    public ApiResponse<CourseMaterialDto> uploadMaterial(
            @PathVariable Integer courseId,
            @PathVariable Integer chapterId,
            @RequestParam("file") MultipartFile file,
            @RequestParam("name") String name) {
        // Determine file type
        String fileName = file.getOriginalFilename();
        String type = "file";
        if (fileName != null) {
            String ext = fileName.substring(fileName.lastIndexOf(".") + 1).toLowerCase();
            if (ext.equals("pdf")) type = "pdf";
            else if (ext.equals("zip") || ext.equals("rar")) type = "zip";
            else if (ext.equals("mp4") || ext.equals("avi") || ext.equals("mov")) type = "video";
        }
        return ApiResponse.success(courseMaterialService.createCourseMaterialWithFile(chapterId, name, type, file));
    }

    @DeleteMapping("/{courseId}/chapters/{chapterId}/materials/{materialId}")
    @PreAuthorize(Roles.ADMIN_OR_TEACHER)
    public ApiResponse<Void> deleteMaterial(
            @PathVariable Integer courseId,
            @PathVariable Integer chapterId,
            @PathVariable Integer materialId) {
        courseMaterialService.deleteCourseMaterial(materialId);
        return ApiResponse.success(null);
    }

    @Data
    public static class CreateChapterRequest {
        private String name;
    }
}
