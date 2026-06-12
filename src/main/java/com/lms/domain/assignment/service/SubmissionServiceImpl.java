package com.lms.domain.assignment.service;

import com.lms.common.exception.ResourceNotFoundException;
import com.lms.domain.assignment.dto.CreateSubmissionRequest;
import com.lms.domain.assignment.dto.GradeSubmissionRequest;
import com.lms.domain.assignment.dto.SubmissionDto;
import com.lms.domain.assignment.entity.Assignment;
import com.lms.domain.assignment.entity.Submission;
import com.lms.domain.assignment.repository.AssignmentRepository;
import com.lms.domain.assignment.repository.SubmissionRepository;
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
public class SubmissionServiceImpl implements SubmissionService {

    private final SubmissionRepository submissionRepository;
    private final AssignmentRepository assignmentRepository;
    private final UserRepository userRepository;
    private final ModelMapper modelMapper;

    @Override
    @Transactional
    public SubmissionDto createSubmission(CreateSubmissionRequest request, Long studentId) {
        Assignment assignment = assignmentRepository.findById(request.getAssignmentId())
                .orElseThrow(() -> new ResourceNotFoundException("Assignment not found"));

        User student = userRepository.findById(studentId)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found"));

        Submission submission = new Submission();
        submission.setAssignment(assignment);
        submission.setStudent(student);
        submission.setFileUrl(request.getFileUrl());
        submission.setNote(request.getNote());
        submission.setStatus("submitted");

        submission = submissionRepository.save(submission);
        return toDto(submission);
    }

    @Override
    public SubmissionDto getSubmissionById(Long id) {
        Submission submission = submissionRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Submission not found"));
        return toDto(submission);
    }

    @Override
    public List<SubmissionDto> getSubmissionsByAssignmentId(Long assignmentId) {
        return submissionRepository.findByAssignmentId(assignmentId).stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public SubmissionDto gradeSubmission(Long id, GradeSubmissionRequest request) {
        Submission submission = submissionRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Submission not found"));

        submission.setGrade(request.getGrade());
        submission.setFeedback(request.getFeedback());
        submission.setStatus("graded");

        submission = submissionRepository.save(submission);
        return toDto(submission);
    }

    @Override
    @Transactional
    public void deleteSubmission(Long id) {
        if (!submissionRepository.existsById(id)) {
            throw new ResourceNotFoundException("Submission not found");
        }
        submissionRepository.deleteById(id);
    }

    private SubmissionDto toDto(Submission submission) {
        SubmissionDto dto = modelMapper.map(submission, SubmissionDto.class);
        dto.setAssignmentId(submission.getAssignment().getId());
        dto.setStudentId(submission.getStudent().getId());
        return dto;
    }
}
