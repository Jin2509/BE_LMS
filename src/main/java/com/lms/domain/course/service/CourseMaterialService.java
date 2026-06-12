package com.lms.domain.course.service;

import com.lms.domain.course.dto.CourseMaterialDto;
import com.lms.domain.course.dto.CreateCourseMaterialRequest;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

public interface CourseMaterialService {
    CourseMaterialDto createCourseMaterial(CreateCourseMaterialRequest request);
    CourseMaterialDto createCourseMaterialWithFile(Integer chapterId, String name, String type, MultipartFile file);
    CourseMaterialDto getCourseMaterialById(Integer id);
    List<CourseMaterialDto> getCourseMaterialsByChapterId(Integer chapterId);
    CourseMaterialDto updateCourseMaterial(Integer id, CreateCourseMaterialRequest request);
    void deleteCourseMaterial(Integer id);
}
