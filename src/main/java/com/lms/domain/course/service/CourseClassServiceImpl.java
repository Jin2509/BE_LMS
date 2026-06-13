package com.lms.domain.course.service;

import com.lms.common.exception.BadRequestException;
import com.lms.common.exception.ResourceNotFoundException;
import com.lms.domain.course.dto.ClassMemberDto;
import com.lms.domain.course.dto.CourseClassDto;
import com.lms.domain.course.dto.CreateCourseClassRequest;
import com.lms.domain.course.entity.ClassMember;
import com.lms.domain.course.entity.ClassMemberId;
import com.lms.domain.course.entity.Course;
import com.lms.domain.course.entity.CourseClass;
import com.lms.domain.course.repository.ClassMemberRepository;
import com.lms.domain.course.repository.CourseClassRepository;
import com.lms.domain.course.repository.CourseRepository;
import com.lms.domain.user.entity.User;
import com.lms.domain.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;

@Service
@RequiredArgsConstructor
public class CourseClassServiceImpl implements CourseClassService {

    private final CourseClassRepository courseClassRepository;
    private final CourseRepository courseRepository;
    private final ClassMemberRepository classMemberRepository;
    private final UserRepository userRepository;

    @Override
    @Transactional
    public CourseClassDto createCourseClass(CreateCourseClassRequest request) {
        CourseClass courseClass = CourseClass.builder()
                .name(requireText(request.getName(), "Tên lớp học không được để trống"))
                .semester(requireText(request.getSemester(), "Học kỳ không được để trống"))
                .build();

        if (request.getInstructorId() != null) {
            User instructor = userRepository.findById(request.getInstructorId())
                    .orElseThrow(() -> new ResourceNotFoundException("Instructor", request.getInstructorId()));
            courseClass.setInstructor(instructor);
        }

        courseClass = courseClassRepository.save(courseClass);
        attachCourse(courseClass, request.getCourseId());
        enrollStudentsByCode(courseClass, request.getStudentIds());
        return toDto(courseClass);
    }

    @Override
    @Transactional(readOnly = true)
    public CourseClassDto getCourseClassById(Integer id) {
        CourseClass courseClass = courseClassRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Course class", id));
        return toDto(courseClass);
    }

    @Override
    @Transactional(readOnly = true)
    public List<CourseClassDto> getAllCourseClasses() {
        return courseClassRepository.findAll().stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public CourseClassDto updateCourseClass(Integer id, CreateCourseClassRequest request) {
        CourseClass courseClass = courseClassRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Course class", id));

        courseClass.setName(requireText(request.getName(), "Tên lớp học không được để trống"));
        courseClass.setSemester(requireText(request.getSemester(), "Học kỳ không được để trống"));

        if (request.getInstructorId() != null) {
            User instructor = userRepository.findById(request.getInstructorId())
                    .orElseThrow(() -> new ResourceNotFoundException("Instructor", request.getInstructorId()));
            courseClass.setInstructor(instructor);
        } else {
            courseClass.setInstructor(null);
        }

        courseClass = courseClassRepository.save(courseClass);
        attachCourse(courseClass, request.getCourseId());
        enrollStudentsByCode(courseClass, request.getStudentIds());
        return toDto(courseClass);
    }

    @Override
    @Transactional
    public void deleteCourseClass(Integer id) {
        if (!courseClassRepository.existsById(id)) {
            throw new ResourceNotFoundException("Course class", id);
        }
        courseClassRepository.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<ClassMemberDto> getClassMembers(Integer classId) {
        ensureClassExists(classId);
        return classMemberRepository.findByCourseClassId(classId).stream()
                .map(this::toMemberDto)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public ClassMemberDto enrollStudent(Integer classId, Integer studentId) {
        CourseClass courseClass = getClassEntity(classId);
        User student = userRepository.findById(studentId)
                .orElseThrow(() -> new ResourceNotFoundException("Student", studentId));
        return toMemberDto(enrollStudent(courseClass, student));
    }

    @Override
    @Transactional
    public ClassMemberDto enrollStudent(Integer classId, String codeId) {
        CourseClass courseClass = getClassEntity(classId);
        User student = findStudentByCode(codeId);
        return toMemberDto(enrollStudent(courseClass, student));
    }

    @Override
    @Transactional
    public List<ClassMemberDto> importClassMembers(Integer classId, MultipartFile file) {
        CourseClass courseClass = getClassEntity(classId);
        Set<String> codeIds = extractStudentCodes(file);
        if (codeIds.isEmpty()) {
            throw new BadRequestException("Không tìm thấy mã sinh viên hợp lệ trong file");
        }
        return codeIds.stream()
                .map(this::findStudentByCode)
                .map(student -> enrollStudent(courseClass, student))
                .map(this::toMemberDto)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public void removeStudent(Integer classId, Integer studentId) {
        ClassMemberId id = new ClassMemberId(classId, studentId);
        if (!classMemberRepository.existsById(id)) {
            throw new ResourceNotFoundException("Class member", studentId);
        }
        classMemberRepository.deleteById(id);
    }

    private CourseClassDto toDto(CourseClass courseClass) {
        List<Course> courses = courseRepository.findByCourseClassId(courseClass.getId());
        Course firstCourse = courses.isEmpty() ? null : courses.get(0);
        CourseClassDto dto = new CourseClassDto();
        dto.setId(courseClass.getId());
        dto.setName(courseClass.getName());
        dto.setSemester(courseClass.getSemester());
        dto.setCreatedAt(courseClass.getCreatedAt());
        dto.setStudentCount((int) classMemberRepository.countByCourseClassId(courseClass.getId()));
        dto.setCourseCount((int) courseRepository.countByCourseClassId(courseClass.getId()));
        if (firstCourse != null) {
            dto.setCourseId(firstCourse.getId());
            dto.setCourseName(firstCourse.getName());
        }
        if (courseClass.getInstructor() != null) {
            dto.setInstructorId(courseClass.getInstructor().getId());
            dto.setInstructorName(courseClass.getInstructor().getName());
            dto.setInstructorEmail(courseClass.getInstructor().getEmail());
            dto.setInstructorPhone(courseClass.getInstructor().getPhone());
        }
        return dto;
    }

    private ClassMemberDto toMemberDto(ClassMember member) {
        User student = member.getStudent();
        return ClassMemberDto.builder()
                .id(student.getId())
                .studentId(student.getCodeId())
                .name(student.getName())
                .email(student.getEmail())
                .phone(student.getPhone())
                .department("")
                .enrolledAt(member.getEnrolledAt())
                .build();
    }

    private void attachCourse(CourseClass courseClass, Integer courseId) {
        if (courseId == null || courseId == 0) {
            return;
        }
        Course course = courseRepository.findById(courseId)
                .orElseThrow(() -> new ResourceNotFoundException("Course", courseId));
        course.setCourseClass(courseClass);
        courseRepository.save(course);
    }

    private void enrollStudentsByCode(CourseClass courseClass, List<String> studentIds) {
        if (studentIds == null) {
            return;
        }
        studentIds.stream()
                .filter(StringUtils::hasText)
                .map(String::trim)
                .distinct()
                .map(this::findStudentByCode)
                .forEach(student -> enrollStudent(courseClass, student));
    }

    private ClassMember enrollStudent(CourseClass courseClass, User student) {
        ClassMemberId id = new ClassMemberId(courseClass.getId(), student.getId());
        return classMemberRepository.findById(id)
                .orElseGet(() -> classMemberRepository.save(ClassMember.builder()
                        .id(id)
                        .courseClass(courseClass)
                        .student(student)
                        .build()));
    }

    private User findStudentByCode(String codeId) {
        String normalized = requireText(codeId, "Mã sinh viên không được để trống");
        return userRepository.findByCodeId(normalized)
                .orElseThrow(() -> new ResourceNotFoundException("Student code", normalized));
    }

    private CourseClass getClassEntity(Integer classId) {
        return courseClassRepository.findById(classId)
                .orElseThrow(() -> new ResourceNotFoundException("Course class", classId));
    }

    private void ensureClassExists(Integer classId) {
        if (!courseClassRepository.existsById(classId)) {
            throw new ResourceNotFoundException("Course class", classId);
        }
    }

    private String requireText(String value, String message) {
        if (!StringUtils.hasText(value)) {
            throw new BadRequestException(message);
        }
        return value.trim();
    }

    private Set<String> extractStudentCodes(MultipartFile file) {
        try {
            byte[] bytes = file.getBytes();
            String fileName = file.getOriginalFilename();
            if (fileName != null && fileName.toLowerCase().endsWith(".xlsx")) {
                return extractCodesFromXlsx(bytes);
            }
            return extractCodes(new String(bytes, StandardCharsets.UTF_8));
        } catch (IOException ex) {
            throw new BadRequestException("Không thể đọc file danh sách sinh viên");
        }
    }

    private Set<String> extractCodesFromXlsx(byte[] bytes) throws IOException {
        Set<String> codes = new LinkedHashSet<>();
        try (ZipInputStream zip = new ZipInputStream(new java.io.ByteArrayInputStream(bytes))) {
            ZipEntry entry;
            while ((entry = zip.getNextEntry()) != null) {
                if (entry.getName().endsWith(".xml")) {
                    codes.addAll(extractCodes(new String(zip.readAllBytes(), StandardCharsets.UTF_8)));
                }
            }
        }
        return codes;
    }

    private Set<String> extractCodes(String content) {
        Set<String> codes = new LinkedHashSet<>();
        Matcher matcher = Pattern.compile("\\b[A-Za-z]{0,4}\\d{3,}\\b").matcher(content);
        while (matcher.find()) {
            codes.add(matcher.group().trim());
        }
        return codes;
    }
}
