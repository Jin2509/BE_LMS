package com.lms.domain.course.repository;

import com.lms.domain.course.entity.CourseClass;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CourseClassRepository extends JpaRepository<CourseClass, Integer> {
    Optional<CourseClass> findByNameAndSemester(String name, String semester);
}
