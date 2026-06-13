package com.lms.domain.schedule.service;

import com.lms.domain.schedule.dto.CreateScheduleRequest;
import com.lms.domain.schedule.dto.ScheduleDto;

import java.util.List;

public interface ScheduleService {
    ScheduleDto createSchedule(CreateScheduleRequest request);
    ScheduleDto getScheduleById(Integer id);
    List<ScheduleDto> getAllSchedules();
    List<ScheduleDto> getSchedulesByCourseId(Integer courseId);
    ScheduleDto updateSchedule(Integer id, CreateScheduleRequest request);
    void deleteSchedule(Integer id);
}
