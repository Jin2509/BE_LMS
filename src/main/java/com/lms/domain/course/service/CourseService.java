package com.lms.domain.course.service;

import com.lms.domain.course.dto.CourseDto;
import com.lms.domain.course.dto.CreateCourseRequest;

import java.util.List;

public interface CourseService {
    CourseDto createCourse(CreateCourseRequest request);
    CourseDto getCourseById(Integer id);
    List<CourseDto> getAllCourses();
    List<CourseDto> getCoursesByClassId(Integer classId);
    CourseDto updateCourse(Integer id, CreateCourseRequest request);
    void deleteCourse(Integer id);
}
