package com.lms.domain.grade.repository;

import com.lms.domain.grade.entity.Grade;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface GradeRepository extends JpaRepository<Grade, Integer> {
    List<Grade> findByStudentId(Integer studentId);
    List<Grade> findByCourseId(Integer courseId);
    List<Grade> findByCourseCourseClassId(Integer classId);
    Optional<Grade> findByStudentIdAndCourseId(Integer studentId, Integer courseId);
}
