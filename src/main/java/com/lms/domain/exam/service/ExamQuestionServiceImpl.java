package com.lms.domain.exam.service;

import com.lms.common.exception.ResourceNotFoundException;
import com.lms.domain.exam.dto.CreateExamQuestionRequest;
import com.lms.domain.exam.dto.ExamQuestionDto;
import com.lms.domain.exam.entity.Exam;
import com.lms.domain.exam.entity.ExamQuestion;
import com.lms.domain.exam.repository.ExamQuestionRepository;
import com.lms.domain.exam.repository.ExamRepository;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ExamQuestionServiceImpl implements ExamQuestionService {

    private final ExamQuestionRepository examQuestionRepository;
    private final ExamRepository examRepository;
    private final ModelMapper modelMapper;

    @Override
    @Transactional
    public ExamQuestionDto createExamQuestion(CreateExamQuestionRequest request) {
        Exam exam = examRepository.findById(request.getExamId())
                .orElseThrow(() -> new ResourceNotFoundException("Exam not found"));

        ExamQuestion question = new ExamQuestion();
        question.setExam(exam);
        question.setText(request.getText());
        question.setType(request.getType() != null ? request.getType() : "essay");
        question.setPoints(request.getPoints() != null ? request.getPoints() : BigDecimal.valueOf(1.00));

        question = examQuestionRepository.save(question);
        return toDto(question);
    }

    @Override
    public ExamQuestionDto getExamQuestionById(Integer id) {
        ExamQuestion question = examQuestionRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Exam question not found"));
        return toDto(question);
    }

    @Override
    public List<ExamQuestionDto> getExamQuestionsByExamId(Integer examId) {
        return examQuestionRepository.findByExamId(examId).stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public ExamQuestionDto updateExamQuestion(Integer id, CreateExamQuestionRequest request) {
        ExamQuestion question = examQuestionRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Exam question not found"));

        if (!question.getExam().getId().equals(request.getExamId())) {
            Exam newExam = examRepository.findById(request.getExamId())
                    .orElseThrow(() -> new ResourceNotFoundException("Exam not found"));
            question.setExam(newExam);
        }

        question.setText(request.getText());
        question.setType(request.getType() != null ? request.getType() : question.getType());
        question.setPoints(request.getPoints() != null ? request.getPoints() : question.getPoints());

        question = examQuestionRepository.save(question);
        return toDto(question);
    }

    @Override
    @Transactional
    public void deleteExamQuestion(Integer id) {
        if (!examQuestionRepository.existsById(id)) {
            throw new ResourceNotFoundException("Exam question not found");
        }
        examQuestionRepository.deleteById(id);
    }

    private ExamQuestionDto toDto(ExamQuestion question) {
        ExamQuestionDto dto = modelMapper.map(question, ExamQuestionDto.class);
        dto.setExamId(question.getExam().getId());
        return dto;
    }
}
