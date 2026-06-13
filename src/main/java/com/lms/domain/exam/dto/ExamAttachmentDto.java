package com.lms.domain.exam.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ExamAttachmentDto {
    private Integer id;
    private Integer examId;
    private String name;
    private String url;
    private String size;
}
