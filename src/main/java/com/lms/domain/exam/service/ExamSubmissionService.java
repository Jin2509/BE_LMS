package com.lms.domain.exam.service;

import com.lms.domain.exam.dto.CreateExamSubmissionRequest;
import com.lms.domain.exam.dto.ExamSubmissionDto;

import java.util.List;

public interface ExamSubmissionService {
    ExamSubmissionDto createExamSubmission(CreateExamSubmissionRequest request, Integer studentId);
    ExamSubmissionDto getExamSubmissionById(Integer id);
    List<ExamSubmissionDto> getExamSubmissionsByExamId(Integer examId);
    void deleteExamSubmission(Integer id);
}
