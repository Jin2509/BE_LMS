package com.lms.domain.exam.service;

import com.lms.common.exception.ResourceNotFoundException;
import com.lms.domain.exam.dto.CreateExamSubmissionRequest;
import com.lms.domain.exam.dto.ExamSubmissionDto;
import com.lms.domain.exam.dto.GradeExamSubmissionRequest;
import com.lms.domain.exam.dto.SubmitExamRequest;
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

import java.math.BigDecimal;
import java.util.Collection;
import java.util.List;
import java.util.Map;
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
    @Transactional
    public ExamSubmissionDto submitExam(Integer examId, SubmitExamRequest request, Integer studentId) {
        Exam exam = examRepository.findById(examId)
                .orElseThrow(() -> new ResourceNotFoundException("Exam not found"));

        User student = userRepository.findById(studentId)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found"));

        ExamSubmission submission = new ExamSubmission();
        submission.setExam(exam);
        submission.setStudent(student);
        submission = examSubmissionRepository.save(submission);

        if (request.getAnswers() != null && !request.getAnswers().isEmpty()) {
            for (Map.Entry<Integer, Object> entry : request.getAnswers().entrySet()) {
                ExamQuestion question = examQuestionRepository.findById(entry.getKey())
                        .orElseThrow(() -> new ResourceNotFoundException("Exam question not found"));

                if (!question.getExam().getId().equals(examId)) {
                    throw new ResourceNotFoundException("Exam question not found");
                }

                ExamAnswer answer = new ExamAnswer();
                answer.setSubmission(submission);
                answer.setQuestion(question);
                answer.setAnswerText(formatAnswerValue(entry.getValue()));
                examAnswerRepository.save(answer);
            }
        }

        return toDto(submission);
    }

    @Override
    @Transactional(readOnly = true)
    public ExamSubmissionDto getExamSubmissionById(Integer id) {
        ExamSubmission submission = examSubmissionRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Exam submission not found"));
        return toDto(submission);
    }

    @Override
    @Transactional(readOnly = true)
    public ExamSubmissionDto getExamResult(Integer examId, Integer studentId) {
        ExamSubmission submission = examSubmissionRepository
                .findFirstByExamIdAndStudentIdOrderBySubmittedAtDesc(examId, studentId)
                .orElseThrow(() -> new ResourceNotFoundException("Exam result not found"));
        return toDto(submission);
    }

    @Override
    @Transactional(readOnly = true)
    public List<ExamSubmissionDto> getExamSubmissionsByExamId(Integer examId) {
        return examSubmissionRepository.findByExamId(examId).stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public ExamSubmissionDto gradeExamSubmission(Integer examId, GradeExamSubmissionRequest request) {
        ExamSubmission submission = examSubmissionRepository
                .findByIdAndExamId(request.getSubmissionId(), examId)
                .orElseThrow(() -> new ResourceNotFoundException("Exam submission not found"));

        BigDecimal grade = resolveGrade(request);
        submission.setScore(grade);
        submission.setFeedback(request.getFeedback());
        submission.setPassed(grade != null && submission.getExam().getTotalPoints() != null
                ? grade.compareTo(submission.getExam().getTotalPoints().multiply(BigDecimal.valueOf(0.5))) >= 0
                : null);

        submission = examSubmissionRepository.save(submission);
        return toDto(submission);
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
        ExamSubmissionDto dto = ExamSubmissionDto.builder()
                .id(submission.getId())
                .examId(submission.getExam().getId())
                .studentId(submission.getStudent().getId())
                .studentName(submission.getStudent().getName())
                .score(submission.getScore())
                .passed(submission.getPassed())
                .feedback(submission.getFeedback())
                .submittedAt(submission.getSubmittedAt())
                .build();
        dto.setAnswers(examAnswerRepository.findBySubmissionId(submission.getId()).stream()
                .map(this::toAnswerDto)
                .collect(Collectors.toList()));
        return dto;
    }

    private com.lms.domain.exam.dto.ExamAnswerDto toAnswerDto(ExamAnswer answer) {
        return com.lms.domain.exam.dto.ExamAnswerDto.builder()
                .id(answer.getId())
                .submissionId(answer.getSubmission().getId())
                .questionId(answer.getQuestion().getId())
                .answerText(answer.getAnswerText())
                .fileUrl(answer.getFileUrl())
                .score(answer.getScore())
                .feedback(answer.getFeedback())
                .build();
    }

    private BigDecimal resolveGrade(GradeExamSubmissionRequest request) {
        if (request.getGrade() != null) {
            return request.getGrade();
        }
        if (request.getScore() != null) {
            return request.getScore();
        }
        return request.getPoints();
    }

    private String formatAnswerValue(Object value) {
        if (value == null) {
            return null;
        }
        if (value instanceof Collection<?> collection) {
            return collection.stream()
                    .map(String::valueOf)
                    .collect(Collectors.joining(","));
        }
        return String.valueOf(value);
    }
}
