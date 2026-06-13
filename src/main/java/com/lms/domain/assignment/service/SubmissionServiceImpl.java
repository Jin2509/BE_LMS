package com.lms.domain.assignment.service;

import com.lms.common.exception.ResourceNotFoundException;
import com.lms.common.service.FileStorageService;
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
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class SubmissionServiceImpl implements SubmissionService {

    private final SubmissionRepository submissionRepository;
    private final AssignmentRepository assignmentRepository;
    private final UserRepository userRepository;
    private final FileStorageService fileStorageService;
    private final ModelMapper modelMapper;

    @Override
    @Transactional
    public SubmissionDto createSubmission(CreateSubmissionRequest request, Integer studentId) {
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
    @Transactional
    public SubmissionDto createSubmissionWithFile(Integer assignmentId, Integer studentId, String note, MultipartFile file) {
        Assignment assignment = assignmentRepository.findById(assignmentId)
                .orElseThrow(() -> new ResourceNotFoundException("Assignment not found"));

        User student = userRepository.findById(studentId)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found"));

        String storedFileName = fileStorageService.storeFile(file, "submissions");
        String fileUrl = fileStorageService.getFileUrl(storedFileName.split("/")[1], "submissions");

        Submission submission = new Submission();
        submission.setAssignment(assignment);
        submission.setStudent(student);
        submission.setFileUrl(fileUrl);
        submission.setNote(note);
        submission.setStatus("submitted");

        submission = submissionRepository.save(submission);
        return toDto(submission);
    }

    @Override
    public SubmissionDto getSubmissionById(Integer id) {
        Submission submission = submissionRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Submission not found"));
        return toDto(submission);
    }

    @Override
    public List<SubmissionDto> getSubmissionsByAssignmentId(Integer assignmentId) {
        return submissionRepository.findByAssignmentId(assignmentId).stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<SubmissionDto> getSubmissionsByStudentId(Integer studentId) {
        return submissionRepository.findByStudentId(studentId).stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public SubmissionDto gradeSubmission(Integer id, GradeSubmissionRequest request) {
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
    public void deleteSubmission(Integer id) {
        if (!submissionRepository.existsById(id)) {
            throw new ResourceNotFoundException("Submission not found");
        }
        submissionRepository.deleteById(id);
    }

    private SubmissionDto toDto(Submission submission) {
        return SubmissionDto.builder()
                .id(submission.getId())
                .assignmentId(submission.getAssignment().getId())
                .studentId(submission.getStudent().getId())
                .fileUrl(submission.getFileUrl())
                .note(submission.getNote())
                .grade(submission.getGrade())
                .feedback(submission.getFeedback())
                .status(submission.getStatus())
                .submittedAt(submission.getSubmittedAt())
                .updatedAt(submission.getUpdatedAt())
                .build();
    }
}
