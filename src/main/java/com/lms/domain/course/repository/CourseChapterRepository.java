package com.lms.domain.course.repository;

import com.lms.domain.course.entity.CourseChapter;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CourseChapterRepository extends JpaRepository<CourseChapter, Integer> {
    List<CourseChapter> findByCourseId(Integer courseId);
    Optional<CourseChapter> findByNameAndCourseId(String name, Integer courseId);
}
