package com.lms.domain.exam.service;

import com.lms.common.exception.ResourceNotFoundException;
import com.lms.common.service.FileStorageService;
import com.lms.domain.exam.dto.ExamAttachmentDto;
import com.lms.domain.exam.entity.Exam;
import com.lms.domain.exam.entity.ExamAttachment;
import com.lms.domain.exam.repository.ExamAttachmentRepository;
import com.lms.domain.exam.repository.ExamRepository;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ExamAttachmentServiceImpl implements ExamAttachmentService {

    private final ExamAttachmentRepository examAttachmentRepository;
    private final ExamRepository examRepository;
    private final FileStorageService fileStorageService;
    private final ModelMapper modelMapper;

    @Override
    @Transactional
    public ExamAttachmentDto createAttachment(Integer examId, MultipartFile file) {
        Exam exam = examRepository.findById(examId)
                .orElseThrow(() -> new ResourceNotFoundException("Exam not found"));

        String storedFileName = fileStorageService.storeFile(file, "exams");
        String fileUrl = fileStorageService.getFileUrl(storedFileName.split("/")[1], "exams");
        long fileSize = file.getSize();

        ExamAttachment attachment = ExamAttachment.builder()
                .exam(exam)
                .name(file.getOriginalFilename())
                .url(fileUrl)
                .size(formatFileSize(fileSize))
                .build();

        attachment = examAttachmentRepository.save(attachment);
        return toDto(attachment);
    }

    @Override
    public ExamAttachmentDto getAttachmentById(Integer id) {
        ExamAttachment attachment = examAttachmentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Attachment not found"));
        return toDto(attachment);
    }

    @Override
    public List<ExamAttachmentDto> getAttachmentsByExamId(Integer examId) {
        return examAttachmentRepository.findByExamId(examId).stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public void deleteAttachment(Integer id) {
        if (!examAttachmentRepository.existsById(id)) {
            throw new ResourceNotFoundException("Attachment not found");
        }
        examAttachmentRepository.deleteById(id);
    }

    private ExamAttachmentDto toDto(ExamAttachment attachment) {
        ExamAttachmentDto dto = modelMapper.map(attachment, ExamAttachmentDto.class);
        dto.setExamId(attachment.getExam().getId());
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
