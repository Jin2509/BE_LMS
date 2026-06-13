package com.lms.domain.user.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UpdateProfileRequest {

    private String name;
    private String email;
    private String studentId;
    private String phone;
    private String bio;
    private String avatar;
    private String address;
    private String specialization;
    private String status;
    private String role;
}
