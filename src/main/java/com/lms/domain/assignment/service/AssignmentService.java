package com.lms.domain.assignment.service;

import com.lms.domain.assignment.dto.AssignmentDto;
import com.lms.domain.assignment.dto.CreateAssignmentRequest;

import java.util.List;

public interface AssignmentService {
    AssignmentDto createAssignment(CreateAssignmentRequest request);
    AssignmentDto getAssignmentById(Integer id);
    List<AssignmentDto> getAllAssignments();
    List<AssignmentDto> getAssignmentsByCourseId(Integer courseId);
    AssignmentDto updateAssignment(Integer id, CreateAssignmentRequest request);
    void deleteAssignment(Integer id);
}
