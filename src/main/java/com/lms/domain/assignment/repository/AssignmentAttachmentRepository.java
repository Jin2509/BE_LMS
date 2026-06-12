package com.lms.domain.assignment.repository;

import com.lms.domain.assignment.entity.AssignmentAttachment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AssignmentAttachmentRepository extends JpaRepository<AssignmentAttachment, Integer> {
    List<AssignmentAttachment> findByAssignmentId(Integer assignmentId);
}
