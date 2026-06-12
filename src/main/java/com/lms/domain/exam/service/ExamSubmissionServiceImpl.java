package com.lms.domain.exam.service;

import com.lms.common.exception.ResourceNotFoundException;
import com.lms.domain.exam.dto.CreateExamSubmissionRequest;
import com.lms.domain.exam.dto.ExamSubmissionDto;
import com.lms.domain.exam.entity.Exam;
import com.lms.domain.exam.entity.ExamAnswer;
import com.lms.domain.exam.entity.ExamQuestion;
import com.lms.domain.exam.entity.ExamSubmission;
import com.lms.domain.exam.repository.ExamAnswerRepository;
import com.lms.domain.exam.repository.ExamQuestionRepository;
import com.lms.domain.exam.repository.ExamRepository;
import com.lms.domain.exam.repository.ExamSubmissionRepository;
import com.lms.domain.user.entity.User;
import com.lms.domain.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ExamSubmissionServiceImpl implements ExamSubmissionService {

    private final ExamSubmissionRepository examSubmissionRepository;
    private final ExamRepository examRepository;
    private final ExamQuestionRepository examQuestionRepository;
    private final ExamAnswerRepository examAnswerRepository;
    private final UserRepository userRepository;
    private final ModelMapper modelMapper;

    @Override
    @Transactional
    public ExamSubmissionDto createExamSubmission(CreateExamSubmissionRequest request, Integer studentId) {
        Exam exam = examRepository.findById(request.getExamId())
                .orElseThrow(() -> new ResourceNotFoundException("Exam not found"));

        User student = userRepository.findById(studentId)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found"));

        ExamSubmission submission = new ExamSubmission();
        submission.setExam(exam);
        submission.setStudent(student);
        submission = examSubmissionRepository.save(submission);

        if (request.getAnswers() != null && !request.getAnswers().isEmpty()) {
            for (CreateExamSubmissionRequest.ExamAnswerRequest answerRequest : request.getAnswers()) {
                ExamQuestion question = examQuestionRepository.findById(answerRequest.getQuestionId())
                        .orElseThrow(() -> new ResourceNotFoundException("Exam question not found"));

                ExamAnswer answer = new ExamAnswer();
                answer.setSubmission(submission);
                answer.setQuestion(question);
                answer.setAnswerText(answerRequest.getAnswerText());
                answer.setFileUrl(answerRequest.getFileUrl());
                examAnswerRepository.save(answer);
            }
        }

        return toDto(submission);
    }

    @Override
    public ExamSubmissionDto getExamSubmissionById(Integer id) {
        ExamSubmission submission = examSubmissionRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Exam submission not found"));
        return toDto(submission);
    }

    @Override
    public List<ExamSubmissionDto> getExamSubmissionsByExamId(Integer examId) {
        return examSubmissionRepository.findByExamId(examId).stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public void deleteExamSubmission(Integer id) {
        if (!examSubmissionRepository.existsById(id)) {
            throw new ResourceNotFoundException("Exam submission not found");
        }
        examSubmissionRepository.deleteById(id);
    }

    private ExamSubmissionDto toDto(ExamSubmission submission) {
        ExamSubmissionDto dto = modelMapper.map(submission, ExamSubmissionDto.class);
        dto.setExamId(submission.getExam().getId());
        dto.setStudentId(submission.getStudent().getId());
        return dto;
    }
}
