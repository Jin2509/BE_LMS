package com.lms.domain.user.service;

import com.lms.common.exception.BadRequestException;
import com.lms.common.exception.ConflictException;
import com.lms.common.exception.ResourceNotFoundException;
import com.lms.domain.user.dto.*;
import com.lms.domain.user.entity.User;
import com.lms.domain.user.repository.RoleRepository;
import com.lms.domain.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;

import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;

    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd");

    @Override
    public Page<UserDto> getAllUsers(String search, String role, String status, int page, int limit) {
        if (page < 0 || limit < 1) {
            throw new BadRequestException("Thông tin phân trang không hợp lệ");
        }

        PageRequest pageRequest = PageRequest.of(page, limit, Sort.by("createdAt").descending());
        Specification<User> spec = buildUserSpec(search, role, status);
        if (spec == null) {
            return userRepository.findAll(pageRequest).map(this::toUserDto);
        }
        return userRepository.findAll(spec, pageRequest).map(this::toUserDto);
    }

    @Override
    public List<UserDto> getAllUsers(String search, String role, String status) {
        Specification<User> spec = buildUserSpec(search, role, status);
        Sort sort = Sort.by("createdAt").descending();
        if (spec == null) {
            return userRepository.findAll(sort).stream().map(this::toUserDto).collect(Collectors.toList());
        }
        return userRepository.findAll(spec, sort).stream().map(this::toUserDto).collect(Collectors.toList());
    }

    @Override
    public List<String> getAllRoles() {
        return roleRepository.findAll().stream()
                .map(role -> role.getName().toUpperCase())
                .distinct()
                .sorted()
                .collect(Collectors.toList());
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
        String name = normalizeRequired(request.getName(), "Họ và tên không được để trống");
        String email = normalizeEmail(request.getEmail());
        String role = normalizeRole(request.getRole());
        String status = normalizeStatus(request.getStatus());
        String codeId = normalizeBlank(request.getStudentId());

        if (userRepository.existsByEmail(email)) {
            throw new ConflictException("Email đã được sử dụng");
        }
        if (StringUtils.hasText(codeId) && userRepository.existsByCodeId(codeId)) {
            throw new ConflictException("MSSV/Mã GV đã được sử dụng");
        }

        User user = User.builder()
                .name(name)
                .email(email)
                .password(passwordEncoder.encode("password"))
                .role(role)
                .status(status)
                .codeId(codeId)
                .phone(normalizeBlank(request.getPhone()))
                .avatarUrl(normalizeBlank(request.getAvatar()))
                .build();

        User saved = userRepository.save(user);
        return toUserDto(saved);
    }

    @Override
    @Transactional
    public UserDto updateUser(Integer id, UpdateProfileRequest request) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User", id));

        if (request.getName() != null) {
            user.setName(normalizeRequired(request.getName(), "Họ và tên không được để trống"));
        }
        if (request.getEmail() != null) {
            String email = normalizeEmail(request.getEmail());
            if (userRepository.existsByEmailAndIdNot(email, id)) {
                throw new ConflictException("Email đã được sử dụng");
            }
            user.setEmail(email);
        }
        if (request.getStudentId() != null) {
            String codeId = normalizeBlank(request.getStudentId());
            if (StringUtils.hasText(codeId) && userRepository.existsByCodeIdAndIdNot(codeId, id)) {
                throw new ConflictException("MSSV/Mã GV đã được sử dụng");
            }
            user.setCodeId(codeId);
        }
        if (request.getPhone() != null) user.setPhone(normalizeBlank(request.getPhone()));
        if (request.getAvatar() != null) user.setAvatarUrl(normalizeBlank(request.getAvatar()));
        if (request.getStatus() != null) user.setStatus(normalizeStatus(request.getStatus()));
        if (request.getRole() != null) user.setRole(normalizeRole(request.getRole()));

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
                .role(user.getRole() != null ? user.getRole().toLowerCase() : null)
                .status(user.getStatus() != null ? user.getStatus().toLowerCase() : null)
                .studentId(user.getCodeId())
                .phone(user.getPhone())
                .avatar(user.getAvatarUrl())
                .createdAt(user.getCreatedAt() != null
                        ? user.getCreatedAt().format(FORMATTER) : null)
                .updatedAt(user.getUpdatedAt() != null
                        ? user.getUpdatedAt().format(FORMATTER) : null)
                .build();
    }

    private Specification<User> buildUserSpec(String search, String role, String status) {
        Specification<User> spec = null;

        if (StringUtils.hasText(search)) {
            String lowered = "%" + search.trim().toLowerCase() + "%";
            Specification<User> searchSpec = (root, query, cb) -> cb.or(
                    cb.like(cb.lower(root.get("name")), lowered),
                    cb.like(cb.lower(root.get("email")), lowered),
                    cb.like(cb.lower(root.get("codeId")), lowered)
            );
            spec = searchSpec;
        }

        if (StringUtils.hasText(role)) {
            String normalizedRole = role.trim().toLowerCase();
            Specification<User> roleSpec = (root, query, cb) -> cb.equal(cb.lower(root.get("role")), normalizedRole);
            spec = spec == null ? roleSpec : spec.and(roleSpec);
        }

        if (StringUtils.hasText(status)) {
            String normalizedStatus = status.trim().toLowerCase();
            Specification<User> statusSpec = (root, query, cb) -> cb.equal(cb.lower(root.get("status")), normalizedStatus);
            spec = spec == null ? statusSpec : spec.and(statusSpec);
        }

        return spec;
    }

    private String normalizeRequired(String value, String message) {
        if (!StringUtils.hasText(value)) {
            throw new BadRequestException(message);
        }
        return value.trim();
    }

    private String normalizeEmail(String email) {
        String normalized = normalizeRequired(email, "Email không được để trống").toLowerCase();
        if (!normalized.matches("^[^\\s@]+@[^\\s@]+\\.[^\\s@]+$")) {
            throw new BadRequestException("Email không hợp lệ");
        }
        return normalized;
    }

    private String normalizeRole(String role) {
        String normalized = StringUtils.hasText(role) ? role.trim().toLowerCase() : "student";
        if (!List.of("admin", "teacher", "student").contains(normalized)) {
            throw new BadRequestException("Vai trò không hợp lệ");
        }
        return normalized;
    }

    private String normalizeStatus(String status) {
        String normalized = StringUtils.hasText(status) ? status.trim().toLowerCase() : "active";
        if (!List.of("active", "inactive").contains(normalized)) {
            throw new BadRequestException("Trạng thái không hợp lệ");
        }
        return normalized;
    }

    private String normalizeBlank(String value) {
        return StringUtils.hasText(value) ? value.trim() : null;
    }
}
