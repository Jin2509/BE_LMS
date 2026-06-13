package com.lms.domain.exam.repository;

import com.lms.domain.exam.entity.ExamAttachment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ExamAttachmentRepository extends JpaRepository<ExamAttachment, Integer> {
    List<ExamAttachment> findByExamId(Integer examId);
}
