package com.lms.domain.exam.service;

import com.lms.domain.exam.dto.CreateExamQuestionRequest;
import com.lms.domain.exam.dto.ExamQuestionDto;

import java.util.List;

public interface ExamQuestionService {
    ExamQuestionDto createExamQuestion(CreateExamQuestionRequest request);
    ExamQuestionDto getExamQuestionById(Long id);
    List<ExamQuestionDto> getExamQuestionsByExamId(Long examId);
    ExamQuestionDto updateExamQuestion(Long id, CreateExamQuestionRequest request);
    void deleteExamQuestion(Long id);
}
