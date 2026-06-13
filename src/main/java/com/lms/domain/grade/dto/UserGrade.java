package com.lms.domain.grade.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UserGrade {
    private Integer id;
    private String name;
    private String course;
    private String type;
    private BigDecimal score;
    private String date;
}

