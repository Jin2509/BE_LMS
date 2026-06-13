package com.lms.domain.assignment.service;

import com.lms.domain.assignment.dto.CreateSubmissionRequest;
import com.lms.domain.assignment.dto.GradeSubmissionRequest;
import com.lms.domain.assignment.dto.SubmissionDto;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

public interface SubmissionService {
    SubmissionDto createSubmission(CreateSubmissionRequest request, Integer studentId);
    SubmissionDto createSubmissionWithFile(Integer assignmentId, Integer studentId, String note, MultipartFile file);
    SubmissionDto getSubmissionById(Integer id);
    List<SubmissionDto> getSubmissionsByAssignmentId(Integer assignmentId);
    List<SubmissionDto> getSubmissionsByStudentId(Integer studentId);
    SubmissionDto gradeSubmission(Integer id, GradeSubmissionRequest request);
    void deleteSubmission(Integer id);
}
