package com.lms.domain.schedule.service;

import com.lms.common.exception.ResourceNotFoundException;
import com.lms.domain.course.entity.Course;
import com.lms.domain.course.repository.CourseRepository;
import com.lms.domain.schedule.dto.CreateScheduleRequest;
import com.lms.domain.schedule.dto.ScheduleDto;
import com.lms.domain.schedule.entity.Schedule;
import com.lms.domain.schedule.repository.ScheduleRepository;
import com.lms.domain.user.entity.User;
import com.lms.domain.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ScheduleServiceImpl implements ScheduleService {

    private final ScheduleRepository scheduleRepository;
    private final CourseRepository courseRepository;
    private final UserRepository userRepository;
    private final ModelMapper modelMapper;

    @Override
    @Transactional
    public ScheduleDto createSchedule(CreateScheduleRequest request) {
        Course course = courseRepository.findById(request.getCourseId())
                .orElseThrow(() -> new ResourceNotFoundException("Course not found"));

        Schedule schedule = new Schedule();
        schedule.setCourse(course);
        if (request.getInstructorId() != null) {
            User instructor = userRepository.findById(request.getInstructorId())
                    .orElseThrow(() -> new ResourceNotFoundException("Instructor not found"));
            schedule.setInstructor(instructor);
        }
        schedule.setTitle(request.getTitle());
        schedule.setType(request.getType());
        schedule.setDayOfWeek(request.getDayOfWeek());
        schedule.setStartTime(request.getStartTime());
        schedule.setEndTime(request.getEndTime());
        schedule.setRoom(request.getRoom());
        schedule.setColor(request.getColor() != null ? request.getColor() : "#3B82F6");

        schedule = scheduleRepository.save(schedule);
        return toDto(schedule);
    }

    @Override
    public ScheduleDto getScheduleById(Integer id) {
        Schedule schedule = scheduleRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Schedule not found"));
        return toDto(schedule);
    }

    @Override
    public List<ScheduleDto> getAllSchedules() {
        return scheduleRepository.findAll().stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<ScheduleDto> getSchedulesByCourseId(Integer courseId) {
        return scheduleRepository.findByCourseId(courseId).stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public ScheduleDto updateSchedule(Integer id, CreateScheduleRequest request) {
        Schedule schedule = scheduleRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Schedule not found"));

        if (!schedule.getCourse().getId().equals(request.getCourseId())) {
            Course newCourse = courseRepository.findById(request.getCourseId())
                    .orElseThrow(() -> new ResourceNotFoundException("Course not found"));
            schedule.setCourse(newCourse);
        }

        if (request.getInstructorId() != null) {
            User instructor = userRepository.findById(request.getInstructorId())
                    .orElseThrow(() -> new ResourceNotFoundException("Instructor not found"));
            schedule.setInstructor(instructor);
        } else {
            schedule.setInstructor(null);
        }

        schedule.setTitle(request.getTitle());
        schedule.setType(request.getType());
        schedule.setDayOfWeek(request.getDayOfWeek());
        schedule.setStartTime(request.getStartTime());
        schedule.setEndTime(request.getEndTime());
        schedule.setRoom(request.getRoom());
        schedule.setColor(request.getColor() != null ? request.getColor() : schedule.getColor());

        schedule = scheduleRepository.save(schedule);
        return toDto(schedule);
    }

    @Override
    @Transactional
    public void deleteSchedule(Integer id) {
        if (!scheduleRepository.existsById(id)) {
            throw new ResourceNotFoundException("Schedule not found");
        }
        scheduleRepository.deleteById(id);
    }

    private ScheduleDto toDto(Schedule schedule) {
        ScheduleDto dto = modelMapper.map(schedule, ScheduleDto.class);
        dto.setCourseId(schedule.getCourse().getId());
        if (schedule.getInstructor() != null) {
            dto.setInstructorId(schedule.getInstructor().getId());
        }
        return dto;
    }
}
