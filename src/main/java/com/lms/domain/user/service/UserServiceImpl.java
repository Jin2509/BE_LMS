package com.lms.user.service;

import com.lms.user.dto.*;
import com.lms.user.entity.Role;
import com.lms.user.entity.User;
import com.lms.user.entity.UserProfile;
import com.lms.user.repository.RoleRepository;
import com.lms.user.repository.UserProfileRepository;
import com.lms.user.repository.UserRepository;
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
    private final RoleRepository roleRepository;
    private final UserProfileRepository userProfileRepository;
    private final PasswordEncoder passwordEncoder;

    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd");

    @Override
    public Page<UserDto> getAllUsers(String search, String role, String status, int page, int limit) {
        PageRequest pageRequest = PageRequest.of(page, limit, Sort.by("createdAt").descending());

        String roleFilter = (role != null && !role.isEmpty()) ? role : null;
        String statusFilter = (status != null && !status.isEmpty()) ? status : null;
        String searchFilter = (search != null && !search.isEmpty()) ? search : null;

        return userRepository
                .findAllWithFilters(searchFilter, roleFilter, statusFilter, pageRequest)
                .map(this::toUserDto);
    }

    @Override
    public UserDto getUserById(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy người dùng"));
        return toUserDto(user);
    }

    @Override
    @Transactional
    public UserDto createUser(UserDto request) {
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new RuntimeException("Email đã được sử dụng");
        }

        Role role = roleRepository.findByName(request.getRole())
                .orElseThrow(() -> new RuntimeException("Vai trò không hợp lệ"));

        User user = User.builder()
                .name(request.getName())
                .email(request.getEmail())
                .password(passwordEncoder.encode("password"))
                .role(role)
                .status("ACTIVE")
                .phone(request.getPhone())
                .bio(request.getBio())
                .build();

        User saved = userRepository.save(user);

        UserProfile profile = UserProfile.builder()
                .user(saved)
                .department("Chưa cập nhật")
                .build();

        if ("STUDENT".equalsIgnoreCase(request.getRole())) {
            profile.setStudentId("SV" + saved.getId());
            profile.setEnrolledYear(String.valueOf(java.time.LocalDate.now().getYear()));
        } else if ("TEACHER".equalsIgnoreCase(request.getRole())) {
            profile.setTeacherId("GV" + saved.getId());
            profile.setPosition("Giảng viên");
        }

        userProfileRepository.save(profile);

        return toUserDto(saved);
    }

    @Override
    @Transactional
    public UserDto updateUser(Long id, UpdateProfileRequest request) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy người dùng"));

        if (request.getName() != null) user.setName(request.getName());
        if (request.getPhone() != null) user.setPhone(request.getPhone());
        if (request.getBio() != null) user.setBio(request.getBio());
        if (request.getAvatar() != null) user.setAvatar(request.getAvatar());
        if (request.getStatus() != null) user.setStatus(request.getStatus().toUpperCase());

        if (request.getRole() != null) {
            Role role = roleRepository.findByName(request.getRole().toUpperCase())
                    .orElseThrow(() -> new RuntimeException("Vai trò không hợp lệ"));
            user.setRole(role);
        }

        return toUserDto(userRepository.save(user));
    }

    @Override
    @Transactional
    public void deleteUser(Long id) {
        if (!userRepository.existsById(id)) {
            throw new RuntimeException("Không tìm thấy người dùng");
        }
        userRepository.deleteById(id);
    }

    @Override
    public UserProfileDto getProfile(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy người dùng"));

        UserProfile profile = userProfileRepository.findByUserId(userId)
                .orElse(UserProfile.builder().user(user).build());

        boolean isStudent = "STUDENT".equalsIgnoreCase(user.getRole().getName());

        return UserProfileDto.builder()
                .id(user.getId())
                .name(user.getName())
                .email(user.getEmail())
                .role(user.getRole().getName())
                .phone(user.getPhone())
                .avatar(user.getAvatar())
                .bio(user.getBio())
                .address(profile.getAddress())
                .department(profile.getDepartment())
                .studentId(isStudent ? profile.getStudentId() : null)
                .enrolledYear(isStudent ? profile.getEnrolledYear() : null)
                .enrolledCourses(isStudent ? 4 : 0)
                .averageScore(isStudent ? "90%" : null)
                .teacherId(!isStudent ? profile.getTeacherId() : null)
                .position(!isStudent ? profile.getPosition() : null)
                .specialization(!isStudent ? profile.getSpecialization() : null)
                .teachingCourses(!isStudent ? 8 : 0)
                .totalStudents(!isStudent ? 156 : 0)
                .joinYear(user.getCreatedAt() != null
                        ? String.valueOf(user.getCreatedAt().getYear()) : "2024")
                .createdAt(user.getCreatedAt() != null
                        ? user.getCreatedAt().format(FORMATTER) : null)
                .build();
    }

    @Override
    @Transactional
    public UserProfileDto updateProfile(Long userId, UpdateProfileRequest request) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy người dùng"));

        if (request.getName() != null) user.setName(request.getName());
        if (request.getPhone() != null) user.setPhone(request.getPhone());
        if (request.getBio() != null) user.setBio(request.getBio());
        if (request.getAvatar() != null) user.setAvatar(request.getAvatar());

        userRepository.save(user);

        UserProfile profile = userProfileRepository.findByUserId(userId)
                .orElse(UserProfile.builder().user(user).build());

        if (request.getAddress() != null) profile.setAddress(request.getAddress());
        if (request.getSpecialization() != null) profile.setSpecialization(request.getSpecialization());

        userProfileRepository.save(profile);

        return getProfile(userId);
    }

    @Override
    public void changePassword(Long userId, ChangePasswordRequest request) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy người dùng"));

        if (!passwordEncoder.matches(request.getOldPassword(), user.getPassword())) {
            throw new RuntimeException("Mật khẩu hiện tại không đúng");
        }

        user.setPassword(passwordEncoder.encode(request.getNewPassword()));
        userRepository.save(user);
    }

    @Override
    @Transactional
    public String uploadAvatar(Long userId, MultipartFile file) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy người dùng"));

        String avatarUrl = "/uploads/avatars/" + userId + "_" + file.getOriginalFilename();
        user.setAvatar(avatarUrl);
        userRepository.save(user);

        return avatarUrl;
    }

    private UserDto toUserDto(User user) {
        return UserDto.builder()
                .id(user.getId())
                .name(user.getName())
                .email(user.getEmail())
                .role(user.getRole().getName())
                .status(user.getStatus())
                .phone(user.getPhone())
                .avatar(user.getAvatar())
                .bio(user.getBio())
                .createdAt(user.getCreatedAt() != null
                        ? user.getCreatedAt().format(FORMATTER) : null)
                .updatedAt(user.getUpdatedAt() != null
                        ? user.getUpdatedAt().format(FORMATTER) : null)
                .build();
    }
}