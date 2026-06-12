package com.lms.domain.course.repository;

import com.lms.domain.course.entity.CourseMaterial;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CourseMaterialRepository extends JpaRepository<CourseMaterial, Integer> {
    List<CourseMaterial> findByChapterId(Integer chapterId);
    Optional<CourseMaterial> findByNameAndChapterId(String name, Integer chapterId);
}
