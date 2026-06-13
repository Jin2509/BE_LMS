package com.lms.domain.exam.service;

import com.lms.domain.exam.dto.CreateExamRequest;
import com.lms.domain.exam.dto.ExamDto;

import java.util.List;

public interface ExamService {
    ExamDto createExam(CreateExamRequest request);
    ExamDto getExamById(Integer id);
    List<ExamDto> getAllExams();
    List<ExamDto> getExamsByCourseId(Integer courseId);
    ExamDto updateExam(Integer id, CreateExamRequest request);
    void deleteExam(Integer id);
}
