package com.lms.domain.user.controller;

import com.lms.domain.user.dto.ChangePasswordRequest;
import com.lms.domain.user.dto.UpdateProfileRequest;
import com.lms.domain.user.dto.UserProfileDto;
import com.lms.domain.user.service.UserService;
import com.lms.security.Roles;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.Map;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
@PreAuthorize(Roles.AUTHENTICATED)
public class ProfileController {

    private final UserService userService;

    @GetMapping("/profile")
    public ResponseEntity<UserProfileDto> getProfile() {
        Integer currentUserId = 1;
        return ResponseEntity.ok(userService.getProfile(currentUserId));
    }

    @PutMapping("/profile")
    public ResponseEntity<UserProfileDto> updateProfile(@RequestBody UpdateProfileRequest request) {
        Integer currentUserId = 1;
        return ResponseEntity.ok(userService.updateProfile(currentUserId, request));
    }

    @PostMapping("/change-password")
    public ResponseEntity<Map<String, String>> changePassword(@RequestBody ChangePasswordRequest request) {
        Integer currentUserId = 1;
        try {
            userService.changePassword(currentUserId, request);
            return ResponseEntity.ok(Map.of("message", "Đổi mật khẩu thành công"));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(Map.of("message", e.getMessage()));
        }
    }

    @PostMapping("/avatar")
    public ResponseEntity<Map<String, String>> uploadAvatar(@RequestParam("file") MultipartFile file) {
        Integer currentUserId = 1;
        String avatarUrl = userService.uploadAvatar(currentUserId, file);
        return ResponseEntity.ok(Map.of("avatarUrl", avatarUrl));
    }
}