package com.lms.domain.user.service;

import com.lms.domain.user.dto.*;
import org.springframework.data.domain.Page;
import org.springframework.web.multipart.MultipartFile;

public interface UserService {

    Page<UserDto> getAllUsers(String search, String role, String status, int page, int limit);

    UserDto getUserById(Long id);

    UserDto createUser(UserDto request);

    UserDto updateUser(Long id, UpdateProfileRequest request);

    void deleteUser(Long id);

    UserProfileDto getProfile(Long userId);

    UserProfileDto updateProfile(Long userId, UpdateProfileRequest request);

    void changePassword(Long userId, ChangePasswordRequest request);

    String uploadAvatar(Long userId, MultipartFile file);
}