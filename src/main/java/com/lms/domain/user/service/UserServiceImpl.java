package com.lms.domain.user.service;

import com.lms.common.exception.ResourceNotFoundException;
import com.lms.domain.user.dto.*;
import com.lms.domain.user.entity.User;
import com.lms.domain.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.time.format.DateTimeFormatter;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd");

    @Override
    public Page<UserDto> getAllUsers(String search, String role, String status, int page, int limit) {
        PageRequest pageRequest = PageRequest.of(page, limit, Sort.by("createdAt").descending());

        return userRepository.findAll(pageRequest).map(this::toUserDto);
    }

    @Override
    public UserDto getUserById(Integer id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User", id));
        return toUserDto(user);
    }

    @Override
    @Transactional
    public UserDto createUser(UserDto request) {
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new RuntimeException("Email đã được sử dụng");
        }

        User user = User.builder()
                .name(request.getName())
                .email(request.getEmail())
                .password(passwordEncoder.encode("password"))
                .role(request.getRole() != null ? request.getRole().toUpperCase() : "STUDENT")
                .status(request.getStatus() != null ? request.getStatus().toUpperCase() : "ACTIVE")
                .phone(request.getPhone())
                .avatarUrl(request.getAvatar())
                .build();

        User saved = userRepository.save(user);
        return toUserDto(saved);
    }

    @Override
    @Transactional
    public UserDto updateUser(Integer id, UpdateProfileRequest request) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User", id));

        if (request.getName() != null) user.setName(request.getName());
        if (request.getPhone() != null) user.setPhone(request.getPhone());
        if (request.getAvatar() != null) user.setAvatarUrl(request.getAvatar());
        if (request.getStatus() != null) user.setStatus(request.getStatus().toUpperCase());
        if (request.getRole() != null) user.setRole(request.getRole().toUpperCase());

        return toUserDto(userRepository.save(user));
    }

    @Override
    @Transactional
    public void deleteUser(Integer id) {
        if (!userRepository.existsById(id)) {
            throw new ResourceNotFoundException("User", id);
        }
        userRepository.deleteById(id);
    }

    @Override
    public UserProfileDto getProfile(Integer userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User", userId));

        return UserProfileDto.builder()
                .id(user.getId())
                .name(user.getName())
                .email(user.getEmail())
                .role(user.getRole())
                .phone(user.getPhone())
                .avatar(user.getAvatarUrl())
                .joinYear(user.getCreatedAt() != null
                        ? String.valueOf(user.getCreatedAt().getYear()) : "2024")
                .createdAt(user.getCreatedAt() != null
                        ? user.getCreatedAt().format(FORMATTER) : null)
                .build();
    }

    @Override
    @Transactional
    public UserProfileDto updateProfile(Integer userId, UpdateProfileRequest request) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User", userId));

        if (request.getName() != null) user.setName(request.getName());
        if (request.getPhone() != null) user.setPhone(request.getPhone());
        if (request.getAvatar() != null) user.setAvatarUrl(request.getAvatar());

        userRepository.save(user);

        return getProfile(userId);
    }

    @Override
    public void changePassword(Integer userId, ChangePasswordRequest request) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User", userId));

        if (!passwordEncoder.matches(request.getOldPassword(), user.getPassword())) {
            throw new RuntimeException("Mật khẩu hiện tại không đúng");
        }

        user.setPassword(passwordEncoder.encode(request.getNewPassword()));
        userRepository.save(user);
    }

    @Override
    @Transactional
    public String uploadAvatar(Integer userId, MultipartFile file) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User", userId));

        String avatarUrl = "/uploads/avatars/" + userId + "_" + file.getOriginalFilename();
        user.setAvatarUrl(avatarUrl);
        userRepository.save(user);

        return avatarUrl;
    }

    private UserDto toUserDto(User user) {
        return UserDto.builder()
                .id(user.getId())
                .name(user.getName())
                .email(user.getEmail())
                .role(user.getRole())
                .status(user.getStatus())
                .phone(user.getPhone())
                .avatar(user.getAvatarUrl())
                .createdAt(user.getCreatedAt() != null
                        ? user.getCreatedAt().format(FORMATTER) : null)
                .updatedAt(user.getUpdatedAt() != null
                        ? user.getUpdatedAt().format(FORMATTER) : null)
                .build();
    }
}
