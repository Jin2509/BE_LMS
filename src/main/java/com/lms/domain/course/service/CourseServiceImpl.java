package com.lms.domain.course.service;

import com.lms.common.exception.ResourceNotFoundException;
import com.lms.domain.course.dto.CourseDto;
import com.lms.domain.course.dto.CreateCourseRequest;
import com.lms.domain.course.entity.Course;
import com.lms.domain.course.entity.CourseClass;
import com.lms.domain.course.repository.CourseClassRepository;
import com.lms.domain.course.repository.CourseRepository;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CourseServiceImpl implements CourseService {

    private final CourseRepository courseRepository;
    private final CourseClassRepository courseClassRepository;
    private final ModelMapper modelMapper;

    @Override
    @Transactional
    public CourseDto createCourse(CreateCourseRequest request) {
        CourseClass courseClass = courseClassRepository.findById(request.getClassId())
                .orElseThrow(() -> new ResourceNotFoundException("Course class not found"));

        Course course = new Course();
        course.setCourseClass(courseClass);
        course.setName(request.getName());
        course.setDescription(request.getDescription());
        course.setThumbnailUrl(request.getThumbnailUrl());

        course = courseRepository.save(course);
        return toDto(course);
    }

    @Override
    public CourseDto getCourseById(Long id) {
        Course course = courseRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Course not found"));
        return toDto(course);
    }

    @Override
    public List<CourseDto> getAllCourses() {
        return courseRepository.findAll().stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<CourseDto> getCoursesByClassId(Long classId) {
        return courseRepository.findByCourseClassId(classId).stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public CourseDto updateCourse(Long id, CreateCourseRequest request) {
        Course course = courseRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Course not found"));

        if (!course.getCourseClass().getId().equals(request.getClassId())) {
            CourseClass newClass = courseClassRepository.findById(request.getClassId())
                    .orElseThrow(() -> new ResourceNotFoundException("Course class not found"));
            course.setCourseClass(newClass);
        }

        course.setName(request.getName());
        course.setDescription(request.getDescription());
        course.setThumbnailUrl(request.getThumbnailUrl());

        course = courseRepository.save(course);
        return toDto(course);
    }

    @Override
    @Transactional
    public void deleteCourse(Long id) {
        if (!courseRepository.existsById(id)) {
            throw new ResourceNotFoundException("Course not found");
        }
        courseRepository.deleteById(id);
    }

    private CourseDto toDto(Course course) {
        CourseDto dto = modelMapper.map(course, CourseDto.class);
        dto.setClassId(course.getCourseClass().getId());
        return dto;
    }
}
