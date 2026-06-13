package com.lms.domain.exam.service;

import com.lms.domain.exam.dto.ExamAttachmentDto;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

public interface ExamAttachmentService {
    ExamAttachmentDto createAttachment(Integer examId, MultipartFile file);
    ExamAttachmentDto getAttachmentById(Integer id);
    List<ExamAttachmentDto> getAttachmentsByExamId(Integer examId);
    void deleteAttachment(Integer id);
}
