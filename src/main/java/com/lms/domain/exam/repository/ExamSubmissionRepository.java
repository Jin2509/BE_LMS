package com.lms.domain.exam.repository;

import com.lms.domain.exam.entity.ExamSubmission;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ExamSubmissionRepository extends JpaRepository<ExamSubmission, Integer> {
    List<ExamSubmission> findByExamId(Integer examId);
    Optional<ExamSubmission> findByIdAndExamId(Integer id, Integer examId);
    Optional<ExamSubmission> findFirstByExamIdAndStudentIdOrderBySubmittedAtDesc(Integer examId, Integer studentId);
    ExamSubmission findByExamIdAndStudentId(Integer examId, Integer studentId);
    List<ExamSubmission> findByStudentId(Integer studentId);
}
