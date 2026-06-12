package com.lms.domain.course.service;

import com.lms.common.exception.ResourceNotFoundException;
import com.lms.domain.course.dto.CourseClassDto;
import com.lms.domain.course.dto.CreateCourseClassRequest;
import com.lms.domain.course.entity.CourseClass;
import com.lms.domain.course.repository.CourseClassRepository;
import com.lms.domain.user.entity.User;
import com.lms.domain.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CourseClassServiceImpl implements CourseClassService {

    private final CourseClassRepository courseClassRepository;
    private final UserRepository userRepository;
    private final ModelMapper modelMapper;

    @Override
    @Transactional
    public CourseClassDto createCourseClass(CreateCourseClassRequest request) {
        CourseClass courseClass = new CourseClass();
        courseClass.setName(request.getName());
        courseClass.setSemester(request.getSemester());

        if (request.getInstructorId() != null) {
            User instructor = userRepository.findById(request.getInstructorId())
                    .orElseThrow(() -> new ResourceNotFoundException("Instructor not found"));
            courseClass.setInstructor(instructor);
        }

        courseClass = courseClassRepository.save(courseClass);
        return toDto(courseClass);
    }

    @Override
    public CourseClassDto getCourseClassById(Integer id) {
        CourseClass courseClass = courseClassRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Course class not found"));
        return toDto(courseClass);
    }

    @Override
    public List<CourseClassDto> getAllCourseClasses() {
        return courseClassRepository.findAll().stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public CourseClassDto updateCourseClass(Integer id, CreateCourseClassRequest request) {
        CourseClass courseClass = courseClassRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Course class not found"));

        courseClass.setName(request.getName());
        courseClass.setSemester(request.getSemester());

        if (request.getInstructorId() != null) {
            User instructor = userRepository.findById(request.getInstructorId())
                    .orElseThrow(() -> new ResourceNotFoundException("Instructor not found"));
            courseClass.setInstructor(instructor);
        } else {
            courseClass.setInstructor(null);
        }

        courseClass = courseClassRepository.save(courseClass);
        return toDto(courseClass);
    }

    @Override
    @Transactional
    public void deleteCourseClass(Integer id) {
        if (!courseClassRepository.existsById(id)) {
            throw new ResourceNotFoundException("Course class not found");
        }
        courseClassRepository.deleteById(id);
    }

    private CourseClassDto toDto(CourseClass courseClass) {
        CourseClassDto dto = modelMapper.map(courseClass, CourseClassDto.class);
        if (courseClass.getInstructor() != null) {
            dto.setInstructorId(courseClass.getInstructor().getId());
        }
        return dto;
    }
}
