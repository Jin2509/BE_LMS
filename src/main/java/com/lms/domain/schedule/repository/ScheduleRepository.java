package com.lms.domain.schedule.repository;

import com.lms.domain.schedule.entity.Schedule;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ScheduleRepository extends JpaRepository<Schedule, Integer> {
    List<Schedule> findByCourseId(Integer courseId);
    Optional<Schedule> findByTitleAndCourseId(String title, Integer courseId);
}
