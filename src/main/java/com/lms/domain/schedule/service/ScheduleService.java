package com.lms.domain.schedule.service;

import com.lms.domain.schedule.dto.CreateScheduleRequest;
import com.lms.domain.schedule.dto.ScheduleDto;

import java.util.List;

public interface ScheduleService {
    ScheduleDto createSchedule(CreateScheduleRequest request);
    ScheduleDto getScheduleById(Long id);
    List<ScheduleDto> getSchedulesByCourseId(Long courseId);
    ScheduleDto updateSchedule(Long id, CreateScheduleRequest request);
    void deleteSchedule(Long id);
}
