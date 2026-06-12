package com.lms.domain.exam.service;

import com.lms.domain.exam.dto.CreateExamRequest;
import com.lms.domain.exam.dto.ExamDto;

import java.util.List;

public interface ExamService {
    ExamDto createExam(CreateExamRequest request);
    ExamDto getExamById(Long id);
    List<ExamDto> getExamsByCourseId(Long courseId);
    ExamDto updateExam(Long id, CreateExamRequest request);
    void deleteExam(Long id);
}
