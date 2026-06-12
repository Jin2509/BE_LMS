package com.lms.domain.exam.service;

import com.lms.domain.exam.dto.CreateExamSubmissionRequest;
import com.lms.domain.exam.dto.ExamSubmissionDto;

import java.util.List;

public interface ExamSubmissionService {
    ExamSubmissionDto createExamSubmission(CreateExamSubmissionRequest request, Long studentId);
    ExamSubmissionDto getExamSubmissionById(Long id);
    List<ExamSubmissionDto> getExamSubmissionsByExamId(Long examId);
    void deleteExamSubmission(Long id);
}
