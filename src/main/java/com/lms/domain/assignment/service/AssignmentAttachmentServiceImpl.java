package com.lms.domain.assignment.service;

import com.lms.common.exception.ResourceNotFoundException;
import com.lms.common.service.FileStorageService;
import com.lms.domain.assignment.dto.AssignmentAttachmentDto;
import com.lms.domain.assignment.entity.Assignment;
import com.lms.domain.assignment.entity.AssignmentAttachment;
import com.lms.domain.assignment.repository.AssignmentAttachmentRepository;
import com.lms.domain.assignment.repository.AssignmentRepository;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AssignmentAttachmentServiceImpl implements AssignmentAttachmentService {

    private final AssignmentAttachmentRepository assignmentAttachmentRepository;
    private final AssignmentRepository assignmentRepository;
    private final FileStorageService fileStorageService;
    private final ModelMapper modelMapper;

    @Override
    @Transactional
    public AssignmentAttachmentDto createAttachment(Integer assignmentId, MultipartFile file) {
        Assignment assignment = assignmentRepository.findById(assignmentId)
                .orElseThrow(() -> new ResourceNotFoundException("Assignment not found"));

        String storedFileName = fileStorageService.storeFile(file, "assignments");
        String fileUrl = fileStorageService.getFileUrl(storedFileName.split("/")[1], "assignments");
        long fileSize = file.getSize();

        AssignmentAttachment attachment = AssignmentAttachment.builder()
                .assignment(assignment)
                .name(file.getOriginalFilename())
                .url(fileUrl)
                .size(formatFileSize(fileSize))
                .build();

        attachment = assignmentAttachmentRepository.save(attachment);
        return toDto(attachment);
    }

    @Override
    public AssignmentAttachmentDto getAttachmentById(Integer id) {
        AssignmentAttachment attachment = assignmentAttachmentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Attachment not found"));
        return toDto(attachment);
    }

    @Override
    public List<AssignmentAttachmentDto> getAttachmentsByAssignmentId(Integer assignmentId) {
        return assignmentAttachmentRepository.findByAssignmentId(assignmentId).stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public void deleteAttachment(Integer id) {
        if (!assignmentAttachmentRepository.existsById(id)) {
            throw new ResourceNotFoundException("Attachment not found");
        }
        assignmentAttachmentRepository.deleteById(id);
    }

    private AssignmentAttachmentDto toDto(AssignmentAttachment attachment) {
        AssignmentAttachmentDto dto = modelMapper.map(attachment, AssignmentAttachmentDto.class);
        dto.setAssignmentId(attachment.getAssignment().getId());
        return dto;
    }

    private String formatFileSize(long size) {
        if (size < 1024) {
            return size + " B";
        } else if (size < 1024 * 1024) {
            return String.format("%.2f KB", size / 1024.0);
        } else {
            return String.format("%.2f MB", size / (1024.0 * 1024.0));
        }
    }
}
