package com.lms.domain.exam.service;

import com.lms.domain.exam.dto.CreateExamQuestionRequest;
import com.lms.domain.exam.dto.ExamQuestionDto;

import java.util.List;

public interface ExamQuestionService {
    ExamQuestionDto createExamQuestion(CreateExamQuestionRequest request);
    ExamQuestionDto getExamQuestionById(Integer id);
    List<ExamQuestionDto> getExamQuestionsByExamId(Integer examId);
    ExamQuestionDto updateExamQuestion(Integer id, CreateExamQuestionRequest request);
    void deleteExamQuestion(Integer id);
}
