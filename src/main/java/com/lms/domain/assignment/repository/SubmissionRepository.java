package com.lms.domain.assignment.repository;

import com.lms.domain.assignment.entity.Submission;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SubmissionRepository extends JpaRepository<Submission, Integer> {
    List<Submission> findByAssignmentId(Integer assignmentId);
    List<Submission> findByStudentId(Integer studentId);
    Submission findByAssignmentIdAndStudentId(Integer assignmentId, Integer studentId);
}
