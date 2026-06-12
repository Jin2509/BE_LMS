package com.lms.domain.assignment.service;

import com.lms.domain.assignment.dto.CreateSubmissionRequest;
import com.lms.domain.assignment.dto.GradeSubmissionRequest;
import com.lms.domain.assignment.dto.SubmissionDto;

import java.util.List;

public interface SubmissionService {
    SubmissionDto createSubmission(CreateSubmissionRequest request, Long studentId);
    SubmissionDto getSubmissionById(Long id);
    List<SubmissionDto> getSubmissionsByAssignmentId(Long assignmentId);
    SubmissionDto gradeSubmission(Long id, GradeSubmissionRequest request);
    void deleteSubmission(Long id);
}
