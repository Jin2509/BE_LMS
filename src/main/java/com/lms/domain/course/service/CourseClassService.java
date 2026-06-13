package com.lms.domain.course.service;

import com.lms.domain.course.dto.ClassMemberDto;
import com.lms.domain.course.dto.CourseClassDto;
import com.lms.domain.course.dto.CreateCourseClassRequest;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

public interface CourseClassService {
    CourseClassDto createCourseClass(CreateCourseClassRequest request);
    CourseClassDto getCourseClassById(Integer id);
    List<CourseClassDto> getAllCourseClasses();
    CourseClassDto updateCourseClass(Integer id, CreateCourseClassRequest request);
    void deleteCourseClass(Integer id);
    List<ClassMemberDto> getClassMembers(Integer classId);
    ClassMemberDto enrollStudent(Integer classId, Integer studentId);
    ClassMemberDto enrollStudent(Integer classId, String codeId);
    List<ClassMemberDto> importClassMembers(Integer classId, MultipartFile file);
    void removeStudent(Integer classId, Integer studentId);
}
