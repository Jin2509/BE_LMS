package com.lms.domain.course.service;

import com.lms.domain.course.dto.CourseChapterDto;
import com.lms.domain.course.dto.CreateCourseChapterRequest;

import java.util.List;

public interface CourseChapterService {
    CourseChapterDto createCourseChapter(CreateCourseChapterRequest request);
    CourseChapterDto getCourseChapterById(Integer id);
    List<CourseChapterDto> getCourseChaptersByCourseId(Integer courseId);
    CourseChapterDto updateCourseChapter(Integer id, CreateCourseChapterRequest request);
    void deleteCourseChapter(Integer id);
}
