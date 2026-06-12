package com.lms.domain.discussion.repository;

import com.lms.domain.discussion.entity.Discussion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface DiscussionRepository extends JpaRepository<Discussion, Integer> {
    List<Discussion> findByCourseId(Integer courseId);
    Optional<Discussion> findByTitleAndCourseId(String title, Integer courseId);
}
