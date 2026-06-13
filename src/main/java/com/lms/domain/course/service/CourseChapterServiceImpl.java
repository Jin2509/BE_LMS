package com.lms.domain.course.service;

import com.lms.common.exception.ResourceNotFoundException;
import com.lms.domain.course.dto.CourseChapterDto;
import com.lms.domain.course.dto.CourseMaterialDto;
import com.lms.domain.course.dto.CreateCourseChapterRequest;
import com.lms.domain.course.entity.Course;
import com.lms.domain.course.entity.CourseChapter;
import com.lms.domain.course.repository.CourseChapterRepository;
import com.lms.domain.course.repository.CourseRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CourseChapterServiceImpl implements CourseChapterService {

    private final CourseChapterRepository courseChapterRepository;
    private final CourseRepository courseRepository;
    private final CourseMaterialService courseMaterialService;

    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    @Override
    @Transactional
    public CourseChapterDto createCourseChapter(CreateCourseChapterRequest request) {
        Course course = courseRepository.findById(request.getCourseId())
                .orElseThrow(() -> new ResourceNotFoundException("Course not found"));

        CourseChapter chapter = new CourseChapter();
        chapter.setCourse(course);
        chapter.setName(request.getName());
        chapter.setSortOrder(request.getSortOrder() != null ? request.getSortOrder() : 0);

        chapter = courseChapterRepository.save(chapter);
        return toDto(chapter);
    }

    @Override
    public CourseChapterDto getCourseChapterById(Integer id) {
        CourseChapter chapter = courseChapterRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Course chapter not found"));
        return toDto(chapter);
    }

    @Override
    public List<CourseChapterDto> getCourseChaptersByCourseId(Integer courseId) {
        return courseChapterRepository.findByCourseId(courseId).stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public CourseChapterDto updateCourseChapter(Integer id, CreateCourseChapterRequest request) {
        CourseChapter chapter = courseChapterRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Course chapter not found"));

        if (!chapter.getCourse().getId().equals(request.getCourseId())) {
            Course newCourse = courseRepository.findById(request.getCourseId())
                    .orElseThrow(() -> new ResourceNotFoundException("Course not found"));
            chapter.setCourse(newCourse);
        }

        chapter.setName(request.getName());
        chapter.setSortOrder(request.getSortOrder() != null ? request.getSortOrder() : chapter.getSortOrder());

        chapter = courseChapterRepository.save(chapter);
        return toDto(chapter);
    }

    @Override
    @Transactional
    public void deleteCourseChapter(Integer id) {
        if (!courseChapterRepository.existsById(id)) {
            throw new ResourceNotFoundException("Course chapter not found");
        }
        courseChapterRepository.deleteById(id);
    }

    private CourseChapterDto toDto(CourseChapter chapter) {
        CourseChapterDto dto = new CourseChapterDto();
        dto.setId(chapter.getId());
        dto.setCourseId(chapter.getCourse().getId());
        dto.setName(chapter.getName());
        dto.setSortOrder(chapter.getSortOrder());

        // Set materials
        List<CourseMaterialDto> materials = courseMaterialService.getCourseMaterialsByChapterId(chapter.getId());
        materials.forEach(material -> {
            if (material.getCreatedAt() != null) {
                material.setDate(material.getCreatedAt().format(DATE_FORMATTER));
            }
        });
        dto.setMaterials(materials);

        return dto;
    }
}
