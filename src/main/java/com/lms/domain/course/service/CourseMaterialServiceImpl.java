package com.lms.domain.course.service;

import com.lms.common.exception.ResourceNotFoundException;
import com.lms.common.service.FileStorageService;
import com.lms.domain.course.dto.CourseMaterialDto;
import com.lms.domain.course.dto.CreateCourseMaterialRequest;
import com.lms.domain.course.entity.CourseChapter;
import com.lms.domain.course.entity.CourseMaterial;
import com.lms.domain.course.repository.CourseChapterRepository;
import com.lms.domain.course.repository.CourseMaterialRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CourseMaterialServiceImpl implements CourseMaterialService {

    private final CourseMaterialRepository courseMaterialRepository;
    private final CourseChapterRepository courseChapterRepository;
    private final FileStorageService fileStorageService;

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
    @Transactional
    public CourseMaterialDto createCourseMaterialWithFile(Integer chapterId, String name, String type, MultipartFile file) {
        CourseChapter chapter = courseChapterRepository.findById(chapterId)
                .orElseThrow(() -> new ResourceNotFoundException("Course chapter not found"));

        String storedFileName = fileStorageService.storeFile(file, "course-materials");
        String fileUrl = fileStorageService.getFileUrl(storedFileName.split("/")[1], "course-materials");
        long fileSize = file.getSize();

        CourseMaterial material = new CourseMaterial();
        material.setChapter(chapter);
        material.setName(name != null ? name : file.getOriginalFilename());
        material.setType(type);
        material.setUrl(fileUrl);
        material.setSize(formatFileSize(fileSize));

        material = courseMaterialRepository.save(material);
        return toDto(material);
    }

    @Override
    public CourseMaterialDto getCourseMaterialById(Integer id) {
        CourseMaterial material = courseMaterialRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Course material not found"));
        return toDto(material);
    }

    @Override
    public List<CourseMaterialDto> getCourseMaterialsByChapterId(Integer chapterId) {
        return courseMaterialRepository.findByChapterId(chapterId).stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public CourseMaterialDto updateCourseMaterial(Integer id, CreateCourseMaterialRequest request) {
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
    public void deleteCourseMaterial(Integer id) {
        if (!courseMaterialRepository.existsById(id)) {
            throw new ResourceNotFoundException("Course material not found");
        }
        courseMaterialRepository.deleteById(id);
    }

    private CourseMaterialDto toDto(CourseMaterial material) {
        CourseMaterialDto dto = new CourseMaterialDto();
        dto.setId(material.getId());
        dto.setChapterId(material.getChapter().getId());
        dto.setName(material.getName());
        dto.setType(material.getType());
        dto.setUrl(material.getUrl());
        dto.setSize(material.getSize());
        dto.setCreatedAt(material.getCreatedAt());
        return dto;
    }

    private String formatFileSize(long size) {
        if (size < 1024) {
            return size + " B";
        } else if (size < 1024 * 1024) {
            return String.format("%.2f KB", size / 1024.0);
        } else {
            return String.format("%.2f MB", size / (1024.0 * 1024.0));
        }
    }
}
