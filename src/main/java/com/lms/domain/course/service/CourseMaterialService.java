package com.lms.domain.course.service;

import com.lms.domain.course.dto.CourseMaterialDto;
import com.lms.domain.course.dto.CreateCourseMaterialRequest;

import java.util.List;

public interface CourseMaterialService {
    CourseMaterialDto createCourseMaterial(CreateCourseMaterialRequest request);
    CourseMaterialDto getCourseMaterialById(Long id);
    List<CourseMaterialDto> getCourseMaterialsByChapterId(Long chapterId);
    CourseMaterialDto updateCourseMaterial(Long id, CreateCourseMaterialRequest request);
    void deleteCourseMaterial(Long id);
}
