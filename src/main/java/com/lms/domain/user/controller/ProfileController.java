package com.lms.domain.user.controller;

import com.lms.domain.user.dto.ChangePasswordRequest;
import com.lms.domain.user.dto.UpdateProfileRequest;
import com.lms.domain.user.dto.UserProfileDto;
import com.lms.domain.user.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.Map;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class ProfileController {

    private final UserService userService;

    @GetMapping("/profile")
    public ResponseEntity<UserProfileDto> getProfile() {
        Long currentUserId = 1L;
        return ResponseEntity.ok(userService.getProfile(currentUserId));
    }

    @PutMapping("/profile")
    public ResponseEntity<UserProfileDto> updateProfile(@RequestBody UpdateProfileRequest request) {
        Long currentUserId = 1L;
        return ResponseEntity.ok(userService.updateProfile(currentUserId, request));
    }

    @PostMapping("/change-password")
    public ResponseEntity<Map<String, String>> changePassword(@RequestBody ChangePasswordRequest request) {
        Long currentUserId = 1L;
        try {
            userService.changePassword(currentUserId, request);
            return ResponseEntity.ok(Map.of("message", "Đổi mật khẩu thành công"));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(Map.of("message", e.getMessage()));
        }
    }

    @PostMapping("/avatar")
    public ResponseEntity<Map<String, String>> uploadAvatar(@RequestParam("file") MultipartFile file) {
        Long currentUserId = 1L;
        String avatarUrl = userService.uploadAvatar(currentUserId, file);
        return ResponseEntity.ok(Map.of("avatarUrl", avatarUrl));
    }
}