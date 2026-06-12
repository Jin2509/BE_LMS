package com.lms.domain.course.service;

import com.lms.common.exception.ResourceNotFoundException;
import com.lms.domain.course.dto.CourseMaterialDto;
import com.lms.domain.course.dto.CreateCourseMaterialRequest;
import com.lms.domain.course.entity.CourseChapter;
import com.lms.domain.course.entity.CourseMaterial;
import com.lms.domain.course.repository.CourseChapterRepository;
import com.lms.domain.course.repository.CourseMaterialRepository;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CourseMaterialServiceImpl implements CourseMaterialService {

    private final CourseMaterialRepository courseMaterialRepository;
    private final CourseChapterRepository courseChapterRepository;
    private final ModelMapper modelMapper;

    @Override
    @Transactional
    public CourseMaterialDto createCourseMaterial(CreateCourseMaterialRequest request) {
        CourseChapter chapter = courseChapterRepository.findById(request.getChapterId())
                .orElseThrow(() -> new ResourceNotFoundException("Course chapter not found"));

        CourseMaterial material = new CourseMaterial();
        material.setChapter(chapter);
        material.setName(request.getName());
        material.setType(request.getType());
        material.setUrl(request.getUrl());
        material.setSize(request.getSize());

        material = courseMaterialRepository.save(material);
        return toDto(material);
    }

    @Override
    public CourseMaterialDto getCourseMaterialById(Long id) {
        CourseMaterial material = courseMaterialRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Course material not found"));
        return toDto(material);
    }

    @Override
    public List<CourseMaterialDto> getCourseMaterialsByChapterId(Long chapterId) {
        return courseMaterialRepository.findByChapterId(chapterId).stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public CourseMaterialDto updateCourseMaterial(Long id, CreateCourseMaterialRequest request) {
        CourseMaterial material = courseMaterialRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Course material not found"));

        if (!material.getChapter().getId().equals(request.getChapterId())) {
            CourseChapter newChapter = courseChapterRepository.findById(request.getChapterId())
                    .orElseThrow(() -> new ResourceNotFoundException("Course chapter not found"));
            material.setChapter(newChapter);
        }

        material.setName(request.getName());
        material.setType(request.getType());
        material.setUrl(request.getUrl());
        material.setSize(request.getSize());

        material = courseMaterialRepository.save(material);
        return toDto(material);
    }

    @Override
    @Transactional
    public void deleteCourseMaterial(Long id) {
        if (!courseMaterialRepository.existsById(id)) {
            throw new ResourceNotFoundException("Course material not found");
        }
        courseMaterialRepository.deleteById(id);
    }

    private CourseMaterialDto toDto(CourseMaterial material) {
        CourseMaterialDto dto = modelMapper.map(material, CourseMaterialDto.class);
        dto.setChapterId(material.getChapter().getId());
        return dto;
    }
}
