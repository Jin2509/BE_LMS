package com.lms.domain.auth.controller;

import com.lms.common.dto.ApiResponse;
import com.lms.domain.auth.dto.LoginRequest;
import com.lms.domain.auth.dto.LoginResponse;
import com.lms.domain.auth.dto.RefreshTokenRequest;
import com.lms.domain.auth.dto.RegisterRequest;
import com.lms.domain.auth.service.AuthService;
import com.lms.security.CustomUserDetails;
import com.lms.security.Roles;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/login")
    public ApiResponse<LoginResponse> login(@Valid @RequestBody LoginRequest request) {
        LoginResponse response = authService.login(request);
        return ApiResponse.success("Login successful", response);
    }

    @PostMapping("/register")
    public ApiResponse<Void> register(@Valid @RequestBody RegisterRequest request) {
        authService.register(request);
        return ApiResponse.success("Registration successful", null);
    }

    @PostMapping("/refresh-token")
    public ApiResponse<LoginResponse> refreshToken(@Valid @RequestBody RefreshTokenRequest request) {
        LoginResponse response = authService.refreshToken(request);
        return ApiResponse.success("Token refreshed successfully", response);
    }

    @GetMapping("/me")
    @PreAuthorize(Roles.AUTHENTICATED)
    public ApiResponse<LoginResponse.UserInfo> me(@AuthenticationPrincipal CustomUserDetails userDetails) {
        return ApiResponse.success(toUserInfo(userDetails));
    }

    @PostMapping("/logout")
    @PreAuthorize(Roles.AUTHENTICATED)
    public ApiResponse<Void> logout() {
        return ApiResponse.success("Logout successful", null);
    }

    private LoginResponse.UserInfo toUserInfo(CustomUserDetails userDetails) {
        String role = userDetails.getUser().getRole();
        return LoginResponse.UserInfo.builder()
                .id(userDetails.getUser().getId())
                .name(userDetails.getUser().getName())
                .email(userDetails.getUser().getEmail())
                .role(role != null ? role.trim().toLowerCase() : "student")
                .avatarUrl(userDetails.getUser().getAvatarUrl())
                .build();
    }
}
