package com.lms.domain.schedule.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ScheduleDto {
    private Integer id;
    private Integer courseId;
    private Integer instructorId;
    private String title;
    private String type;
    private Integer dayOfWeek;
    private LocalTime startTime;
    private LocalTime endTime;
    private String room;
    private String color;
}
