package com.lms.domain.exam.repository;

import com.lms.domain.exam.entity.ExamAnswer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ExamAnswerRepository extends JpaRepository<ExamAnswer, Integer> {
    List<ExamAnswer> findBySubmissionId(Integer submissionId);
}
