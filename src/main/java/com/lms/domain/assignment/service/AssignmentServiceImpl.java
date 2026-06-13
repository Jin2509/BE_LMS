package com.lms.domain.assignment.service;

import com.lms.common.exception.ResourceNotFoundException;
import com.lms.domain.assignment.dto.AssignmentAttachmentDto;
import com.lms.domain.assignment.dto.AssignmentDto;
import com.lms.domain.assignment.dto.CreateAssignmentRequest;
import com.lms.domain.assignment.entity.Assignment;
import com.lms.domain.assignment.entity.AssignmentAttachment;
import com.lms.domain.assignment.repository.AssignmentRepository;
import com.lms.domain.course.entity.Course;
import com.lms.domain.course.repository.CourseRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AssignmentServiceImpl implements AssignmentService {

    private final AssignmentRepository assignmentRepository;
    private final CourseRepository courseRepository;

    @Override
    @Transactional
    public AssignmentDto createAssignment(CreateAssignmentRequest request) {
        Course course = courseRepository.findById(request.getCourseId())
                .orElseThrow(() -> new ResourceNotFoundException("Course not found"));

        Assignment assignment = new Assignment();
        assignment.setCourse(course);
        assignment.setName(request.getName());
        assignment.setDescription(request.getDescription());
        assignment.setDueDate(request.getDueDate());
        assignment.setMaxScore(request.getMaxScore() != null ? request.getMaxScore() : BigDecimal.valueOf(10.00));

        assignment = assignmentRepository.save(assignment);
        return toDto(assignment);
    }

    @Override
    @Transactional(readOnly = true)
    public AssignmentDto getAssignmentById(Integer id) {
        Assignment assignment = assignmentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Assignment not found"));
        return toDto(assignment);
    }

    @Override
    @Transactional(readOnly = true)
    public List<AssignmentDto> getAllAssignments() {
        return assignmentRepository.findAll().stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<AssignmentDto> getAssignmentsByCourseId(Integer courseId) {
        return assignmentRepository.findByCourseId(courseId).stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public AssignmentDto updateAssignment(Integer id, CreateAssignmentRequest request) {
        Assignment assignment = assignmentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Assignment not found"));

        if (!assignment.getCourse().getId().equals(request.getCourseId())) {
            Course newCourse = courseRepository.findById(request.getCourseId())
                    .orElseThrow(() -> new ResourceNotFoundException("Course not found"));
            assignment.setCourse(newCourse);
        }

        assignment.setName(request.getName());
        assignment.setDescription(request.getDescription());
        assignment.setDueDate(request.getDueDate());
        assignment.setMaxScore(request.getMaxScore() != null ? request.getMaxScore() : assignment.getMaxScore());

        assignment = assignmentRepository.save(assignment);
        return toDto(assignment);
    }

    @Override
    @Transactional
    public void deleteAssignment(Integer id) {
        if (!assignmentRepository.existsById(id)) {
            throw new ResourceNotFoundException("Assignment not found");
        }
        assignmentRepository.deleteById(id);
    }

    private AssignmentDto toDto(Assignment assignment) {
        return AssignmentDto.builder()
                .id(assignment.getId())
                .courseId(assignment.getCourse().getId())
                .name(assignment.getName())
                .description(assignment.getDescription())
                .dueDate(assignment.getDueDate())
                .maxScore(assignment.getMaxScore())
                .attachments(assignment.getAttachments().stream()
                        .map(this::toAttachmentDto)
                        .collect(Collectors.toList()))
                .createdAt(assignment.getCreatedAt())
                .build();
    }

    private AssignmentAttachmentDto toAttachmentDto(AssignmentAttachment attachment) {
        return new AssignmentAttachmentDto(
                attachment.getId(),
                attachment.getAssignment().getId(),
                attachment.getName(),
                attachment.getUrl(),
                attachment.getSize()
        );
    }
}
