package com.lms.domain.assignment.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AssignmentAttachmentDto {
    private Integer id;
    private Integer assignmentId;
    private String name;
    private String url;
    private String size;
}
