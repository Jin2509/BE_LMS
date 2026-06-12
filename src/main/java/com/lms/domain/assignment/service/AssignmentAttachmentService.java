package com.lms.domain.assignment.service;

import com.lms.domain.assignment.dto.AssignmentAttachmentDto;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

public interface AssignmentAttachmentService {
    AssignmentAttachmentDto createAttachment(Integer assignmentId, MultipartFile file);
    AssignmentAttachmentDto getAttachmentById(Integer id);
    List<AssignmentAttachmentDto> getAttachmentsByAssignmentId(Integer assignmentId);
    void deleteAttachment(Integer id);
}
