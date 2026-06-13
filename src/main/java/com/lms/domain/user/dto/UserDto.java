package com.lms.domain.user.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UserDto {

    private Integer id;
    private String name;
    private String email;
    private String role;
    private String status;
    private String studentId;
    private String phone;
    private String avatar;
    private String bio;
    private String createdAt;
    private String updatedAt;
}
