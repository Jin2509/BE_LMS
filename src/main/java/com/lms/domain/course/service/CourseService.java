package com.lms.domain.course.service;

import com.lms.domain.course.dto.CourseDto;
import com.lms.domain.course.dto.CreateCourseRequest;

import java.util.List;

public interface CourseService {
    CourseDto createCourse(CreateCourseRequest request);
    CourseDto getCourseById(Long id);
    List<CourseDto> getAllCourses();
    List<CourseDto> getCoursesByClassId(Long classId);
    CourseDto updateCourse(Long id, CreateCourseRequest request);
    void deleteCourse(Long id);
}
