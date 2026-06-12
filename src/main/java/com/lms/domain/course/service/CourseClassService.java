package com.lms.domain.course.service;

import com.lms.domain.course.dto.CourseClassDto;
import com.lms.domain.course.dto.CreateCourseClassRequest;

import java.util.List;

public interface CourseClassService {
    CourseClassDto createCourseClass(CreateCourseClassRequest request);
    CourseClassDto getCourseClassById(Integer id);
    List<CourseClassDto> getAllCourseClasses();
    CourseClassDto updateCourseClass(Integer id, CreateCourseClassRequest request);
    void deleteCourseClass(Integer id);
}
