package com.lms.domain.exam.service;

import com.lms.domain.exam.dto.CreateExamSubmissionRequest;
import com.lms.domain.exam.dto.ExamSubmissionDto;
import com.lms.domain.exam.dto.GradeExamSubmissionRequest;
import com.lms.domain.exam.dto.SubmitExamRequest;

import java.util.List;

public interface ExamSubmissionService {
    ExamSubmissionDto createExamSubmission(CreateExamSubmissionRequest request, Integer studentId);
    ExamSubmissionDto submitExam(Integer examId, SubmitExamRequest request, Integer studentId);
    ExamSubmissionDto getExamSubmissionById(Integer id);
    ExamSubmissionDto getExamResult(Integer examId, Integer studentId);
    List<ExamSubmissionDto> getExamSubmissionsByExamId(Integer examId);
    ExamSubmissionDto gradeExamSubmission(Integer examId, GradeExamSubmissionRequest request);
    void deleteExamSubmission(Integer id);
}
