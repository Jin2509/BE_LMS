package com.lms.domain.user.service;

import com.lms.domain.user.dto.*;
import org.springframework.data.domain.Page;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

public interface UserService {

    Page<UserDto> getAllUsers(String search, String role, String status, int page, int limit);

    List<UserDto> getAllUsers(String search, String role, String status);

    List<String> getAllRoles();

    UserDto getUserById(Integer id);

    UserDto createUser(UserDto request);

    UserDto updateUser(Integer id, UpdateProfileRequest request);

    void deleteUser(Integer id);

    UserProfileDto getProfile(Integer userId);

    UserProfileDto updateProfile(Integer userId, UpdateProfileRequest request);

    void changePassword(Integer userId, ChangePasswordRequest request);

    String uploadAvatar(Integer userId, MultipartFile file);
}
