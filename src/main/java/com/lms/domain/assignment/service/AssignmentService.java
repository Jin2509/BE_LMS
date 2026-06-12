package com.lms.domain.assignment.service;

import com.lms.domain.assignment.dto.AssignmentDto;
import com.lms.domain.assignment.dto.CreateAssignmentRequest;

import java.util.List;

public interface AssignmentService {
    AssignmentDto createAssignment(CreateAssignmentRequest request);
    AssignmentDto getAssignmentById(Long id);
    List<AssignmentDto> getAssignmentsByCourseId(Long courseId);
    AssignmentDto updateAssignment(Long id, CreateAssignmentRequest request);
    void deleteAssignment(Long id);
}
