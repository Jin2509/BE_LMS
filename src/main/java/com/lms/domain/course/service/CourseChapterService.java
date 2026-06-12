package com.lms.domain.course.service;

import com.lms.domain.course.dto.CourseChapterDto;
import com.lms.domain.course.dto.CreateCourseChapterRequest;

import java.util.List;

public interface CourseChapterService {
    CourseChapterDto createCourseChapter(CreateCourseChapterRequest request);
    CourseChapterDto getCourseChapterById(Long id);
    List<CourseChapterDto> getCourseChaptersByCourseId(Long courseId);
    CourseChapterDto updateCourseChapter(Long id, CreateCourseChapterRequest request);
    void deleteCourseChapter(Long id);
}
