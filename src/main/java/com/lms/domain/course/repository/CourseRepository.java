package com.lms.domain.course.repository;

import com.lms.domain.course.entity.Course;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CourseRepository extends JpaRepository<Course, Integer> {
    List<Course> findByCourseClassId(Integer classId);
    Optional<Course> findByNameAndCourseClassId(String name, Integer classId);
    long countByCourseClassId(Integer classId);
}
