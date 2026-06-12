package com.lms.domain.course.service;

import com.lms.domain.course.dto.CourseClassDto;
import com.lms.domain.course.dto.CreateCourseClassRequest;

import java.util.List;

public interface CourseClassService {
    CourseClassDto createCourseClass(CreateCourseClassRequest request);
    CourseClassDto getCourseClassById(Long id);
    List<CourseClassDto> getAllCourseClasses();
    CourseClassDto updateCourseClass(Long id, CreateCourseClassRequest request);
    void deleteCourseClass(Long id);
}
