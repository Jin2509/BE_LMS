package com.lms.domain.exam.service;

import com.lms.common.exception.ResourceNotFoundException;
import com.lms.domain.course.entity.Course;
import com.lms.domain.course.repository.CourseRepository;
import com.lms.domain.exam.dto.CreateExamRequest;
import com.lms.domain.exam.dto.ExamAttachmentDto;
import com.lms.domain.exam.dto.ExamDto;
import com.lms.domain.exam.dto.ExamQuestionDto;
import com.lms.domain.exam.entity.Exam;
import com.lms.domain.exam.entity.ExamAttachment;
import com.lms.domain.exam.entity.ExamQuestion;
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
public class ExamServiceImpl implements ExamService {

    private final ExamRepository examRepository;
    private final CourseRepository courseRepository;
    private final ModelMapper modelMapper;

    @Override
    @Transactional
    public ExamDto createExam(CreateExamRequest request) {
        Course course = courseRepository.findById(request.getCourseId())
                .orElseThrow(() -> new ResourceNotFoundException("Course not found"));

        Exam exam = new Exam();
        exam.setCourse(course);
        exam.setName(request.getName());
        exam.setDescription(request.getDescription());
        exam.setDate(request.getDate());
        exam.setDuration(request.getDuration());
        exam.setTotalPoints(request.getTotalPoints() != null ? request.getTotalPoints() : BigDecimal.valueOf(10.00));
        exam.setStatus("upcoming");

        exam = examRepository.save(exam);
        return toDto(exam);
    }

    @Override
    @Transactional(readOnly = true)
    public ExamDto getExamById(Integer id) {
        Exam exam = examRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Exam not found"));
        return toDto(exam);
    }

    @Override
    @Transactional(readOnly = true)
    public List<ExamDto> getAllExams() {
        return examRepository.findAll().stream()
                .map(this::toListDto)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<ExamDto> getExamsByCourseId(Integer courseId) {
        return examRepository.findByCourseId(courseId).stream()
                .map(this::toListDto)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public ExamDto updateExam(Integer id, CreateExamRequest request) {
        Exam exam = examRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Exam not found"));

        if (!exam.getCourse().getId().equals(request.getCourseId())) {
            Course newCourse = courseRepository.findById(request.getCourseId())
                    .orElseThrow(() -> new ResourceNotFoundException("Course not found"));
            exam.setCourse(newCourse);
        }

        exam.setName(request.getName());
        exam.setDescription(request.getDescription());
        exam.setDate(request.getDate());
        exam.setDuration(request.getDuration());
        exam.setTotalPoints(request.getTotalPoints() != null ? request.getTotalPoints() : exam.getTotalPoints());

        exam = examRepository.save(exam);
        return toDto(exam);
    }

    @Override
    @Transactional
    public void deleteExam(Integer id) {
        if (!examRepository.existsById(id)) {
            throw new ResourceNotFoundException("Exam not found");
        }
        examRepository.deleteById(id);
    }

    private ExamDto toDto(Exam exam) {
        ExamDto dto = toListDto(exam);
        dto.setQuestions(exam.getQuestions().stream()
                .map(this::toQuestionDto)
                .collect(Collectors.toList()));
        dto.setAttachments(exam.getAttachments().stream()
                .map(this::toAttachmentDto)
                .collect(Collectors.toList()));
        return dto;
    }

    private ExamDto toListDto(Exam exam) {
        return ExamDto.builder()
                .id(exam.getId())
                .courseId(exam.getCourse().getId())
                .name(exam.getName())
                .description(exam.getDescription())
                .date(exam.getDate())
                .duration(exam.getDuration())
                .totalPoints(exam.getTotalPoints())
                .status(exam.getStatus())
                .createdAt(exam.getCreatedAt())
                .build();
    }

    private ExamAttachmentDto toAttachmentDto(ExamAttachment attachment) {
        return new ExamAttachmentDto(
                attachment.getId(),
                attachment.getExam().getId(),
                attachment.getName(),
                attachment.getUrl(),
                attachment.getSize()
        );
    }

    private ExamQuestionDto toQuestionDto(ExamQuestion question) {
        return ExamQuestionDto.builder()
                .id(question.getId())
                .examId(question.getExam().getId())
                .text(question.getText())
                .type(question.getType())
                .points(question.getPoints())
                .build();
    }
}
