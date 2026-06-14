package com.lms.domain.user.controller;

import com.lms.common.dto.ApiResponse;
import com.lms.common.exception.AccessDeniedException;
import com.lms.domain.user.dto.UpdateProfileRequest;
import com.lms.domain.user.dto.UserDto;
import com.lms.domain.user.service.UserService;
import com.lms.security.CustomUserDetails;
import com.lms.security.Roles;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.web.PagedModel;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
@PreAuthorize(Roles.AUTHENTICATED)
public class UserController {

    private final UserService userService;

    @GetMapping
    @PreAuthorize(Roles.ADMIN_OR_TEACHER)
    public ApiResponse<?> getAllUsers(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @RequestParam(required = false) String query,
            @RequestParam(required = false) String search,
            @RequestParam(required = false) String role,
            @RequestParam(required = false) String status,
            @RequestParam(required = false) Integer page,
            @RequestParam(required = false) Integer limit) {
        ensureCanListUsers(userDetails, role);
        String keyword = query != null ? query : search;
        if (page == null && limit == null) {
            return ApiResponse.success(userService.getAllUsers(keyword, role, status));
        }
        Page<UserDto> users = userService.getAllUsers(keyword, role, status, page == null ? 0 : page, limit == null ? 20 : limit);
        return ApiResponse.success(new PagedModel<>(users));
    }

    @GetMapping("/roles")
    @PreAuthorize(Roles.ADMIN_ONLY)
    public ApiResponse<List<String>> getAllRoles() {
        return ApiResponse.success(userService.getAllRoles());
    }

    @GetMapping("/{id}")
    public ApiResponse<UserDto> getUserById(@PathVariable Integer id) {
        return ApiResponse.success(userService.getUserById(id));
    }

    @PostMapping
    @PreAuthorize(Roles.ADMIN_ONLY)
    public ApiResponse<UserDto> createUser(@RequestBody UserDto request) {
        return ApiResponse.success(userService.createUser(request));
    }

    @PutMapping("/{id}")
    @PreAuthorize(Roles.ADMIN_ONLY)
    public ApiResponse<UserDto> updateUser(
            @PathVariable Integer id,
            @RequestBody UpdateProfileRequest request) {
        return ApiResponse.success(userService.updateUser(id, request));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize(Roles.ADMIN_ONLY)
    public ApiResponse<Void> deleteUser(@PathVariable Integer id) {
        userService.deleteUser(id);
        return ApiResponse.success(null);
    }

    private void ensureCanListUsers(CustomUserDetails userDetails, String roleFilter) {
        if (userDetails == null || userDetails.getUser() == null) {
            throw new AccessDeniedException("Không có quyền truy cập");
        }
        String currentRole = userDetails.getUser().getRole() != null
                ? userDetails.getUser().getRole().trim().toLowerCase()
                : "";
        if (Roles.ADMIN.equals(currentRole)) {
            return;
        }
        if (Roles.TEACHER.equals(currentRole) && Roles.STUDENT.equalsIgnoreCase(roleFilter != null ? roleFilter.trim() : "")) {
            return;
        }
        throw new AccessDeniedException("Giảng viên chỉ được xem danh sách sinh viên");
    }
}
