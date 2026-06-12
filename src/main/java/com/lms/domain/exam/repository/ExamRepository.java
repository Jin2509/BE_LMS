package com.lms.domain.exam.repository;

import com.lms.domain.exam.entity.Exam;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ExamRepository extends JpaRepository<Exam, Integer> {
    List<Exam> findByCourseId(Integer courseId);
    Optional<Exam> findByNameAndCourseId(String name, Integer courseId);
}
