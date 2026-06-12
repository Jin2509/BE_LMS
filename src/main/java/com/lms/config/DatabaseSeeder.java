package com.lms.config;

import com.lms.domain.assignment.entity.Assignment;
import com.lms.domain.assignment.repository.AssignmentRepository;
import com.lms.domain.course.entity.ClassMember;
import com.lms.domain.course.entity.ClassMemberId;
import com.lms.domain.course.entity.Course;
import com.lms.domain.course.entity.CourseChapter;
import com.lms.domain.course.entity.CourseClass;
import com.lms.domain.course.entity.CourseMaterial;
import com.lms.domain.course.repository.ClassMemberRepository;
import com.lms.domain.course.repository.CourseChapterRepository;
import com.lms.domain.course.repository.CourseClassRepository;
import com.lms.domain.course.repository.CourseMaterialRepository;
import com.lms.domain.course.repository.CourseRepository;
import com.lms.domain.discussion.entity.Discussion;
import com.lms.domain.discussion.repository.DiscussionRepository;
import com.lms.domain.exam.entity.Exam;
import com.lms.domain.exam.repository.ExamRepository;
import com.lms.domain.schedule.entity.Schedule;
import com.lms.domain.schedule.repository.ScheduleRepository;
import com.lms.domain.user.entity.User;
import com.lms.domain.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;
import java.util.Optional;

@Component
@RequiredArgsConstructor
@Slf4j
public class DatabaseSeeder implements CommandLineRunner {

    private final UserRepository userRepository;
    private final CourseClassRepository courseClassRepository;
    private final CourseRepository courseRepository;
    private final CourseChapterRepository courseChapterRepository;
    private final CourseMaterialRepository courseMaterialRepository;
    private final AssignmentRepository assignmentRepository;
    private final ExamRepository examRepository;
    private final ScheduleRepository scheduleRepository;
    private final DiscussionRepository discussionRepository;
    private final ClassMemberRepository classMemberRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {
        log.info("=== BẮT ĐẦU QUY TRÌNH SEED DỮ LIỆU ===");

        String encodedPassword = passwordEncoder.encode("123456");

        // 1. SEED USERS
        User admin = createOrUpdateUser("Admin System", "admin@lms.com", encodedPassword, "admin", "AD001", "0900000000");
        User student1 = createOrUpdateUser("Nguyen Van A", "nva@student.com", encodedPassword, "student", "SV001", "0901234567");
        User student2 = createOrUpdateUser("Le Thi C", "ltc@student.com", encodedPassword, "student", "SV002", "0912345678");
        User student3 = createOrUpdateUser("Hoang Van E", "hve@student.com", encodedPassword, "student", "SV003", "0934567890");
        User teacher1 = createOrUpdateUser("Tran Van B", "tvb@teacher.com", encodedPassword, "teacher", "GV001", "0987654321");
        User teacher2 = createOrUpdateUser("Pham Van D", "pvd@teacher.com", encodedPassword, "teacher", "GV002", "0923456789");

        // 2. SEED CLASSES
        CourseClass class1 = createClassIfNotExist("Lớp Lập trình C++ Cơ bản", "Học kỳ 1 - 2026", teacher1);
        CourseClass class2 = createClassIfNotExist("Lớp Java nâng cao", "Học kỳ 1 - 2026", teacher2);
        CourseClass class3 = createClassIfNotExist("Lớp Web Service với NestJS", "Học kỳ 1 - 2026", teacher1);
        CourseClass class4 = createClassIfNotExist("Lớp Kiến trúc Phần mềm", "Học kỳ 1 - 2026", teacher2);

        // 3. ENROLL STUDENTS IN CLASSES
        enrollStudents(class1, List.of(student1, student2, student3));
        enrollStudents(class2, List.of(student1, student2));
        enrollStudents(class3, List.of(student2, student3));
        enrollStudents(class4, List.of(student1, student3));

        // 4. SEED COURSES
        Course course1 = createCourseIfNotExist(class1, "Khóa học C++ Cơ bản", "Cung cấp kiến thức nền tảng về C++");
        Course course2 = createCourseIfNotExist(class2, "Khóa học Java nâng cao", "Học Java cho lập trình viên hướng đối tượng chuyên sâu");
        Course course3 = createCourseIfNotExist(class3, "Khóa học Backend NestJS", "Xây dựng RESTful API chuẩn Enterprise");
        Course course4 = createCourseIfNotExist(class4, "Khóa học Software Architecture", "Tìm hiểu Design Patterns và Microservices");

        // 5. SEED COURSE CHAPTERS
        CourseChapter ch1 = createChapterIfNotExist(course1, "Chương 1: Biến và kiểu dữ liệu", 1);
        CourseChapter ch2 = createChapterIfNotExist(course1, "Chương 2: Vòng lặp và điều kiện", 2);
        CourseChapter ch3 = createChapterIfNotExist(course1, "Chương 3: Mảng và Con trỏ trong C++", 3);
        CourseChapter ch4 = createChapterIfNotExist(course1, "Chương 4: Lập trình hướng đối tượng cơ bản", 4);

        // 6. SEED COURSE MATERIALS
        createMaterialIfNotExist(ch1, "Bài giảng Biến và kiểu dữ liệu", "pdf", "/files/chuong1.pdf", "2MB");
        createMaterialIfNotExist(ch1, "Video hướng dẫn thực hành", "video", "/videos/chuong1.mp4", "150MB");
        createMaterialIfNotExist(ch1, "Source code mẫu Lab 1", "code", "/files/lab1.cpp", "15KB");
        createMaterialIfNotExist(ch1, "Tài liệu đọc thêm tổng quan", "link", "https://cppreference.com", "-");

        // 7. SEED ASSIGNMENTS
        createAssignmentIfNotExist(course1, "Bài tập Lab 1: Cấu trúc điều kiện", "Nộp file .cpp giải bài tập chương 1 & 2", LocalDateTime.now().plusDays(7));
        createAssignmentIfNotExist(course1, "Bài tập Lab 2: Quản lý mảng động", "Áp dụng pointer để cấp phát mảng", LocalDateTime.now().plusDays(14));
        createAssignmentIfNotExist(course2, "Assignment 1: Spring Boot REST API", "Tạo các CRUD cơ bản cho ứng dụng", LocalDateTime.now().plusDays(10));
        createAssignmentIfNotExist(course3, "NestJS Guard & Authentication", "Triển khai JWT Auth tích hợp Passport", LocalDateTime.now().plusDays(5));

        // 8. SEED EXAMS
        createExamIfNotExist(course1, "Kiểm tra giữa kỳ C++", "Thi trắc nghiệm kết hợp tự luận", LocalDateTime.now().plusDays(20), 60);
        createExamIfNotExist(course2, "Thi cuối kỳ Java chuyên sâu", "Thi thực hành lập trình trên máy", LocalDateTime.now().plusDays(30), 120);
        createExamIfNotExist(course3, "Quiz 1: Tổng quan NestJS Modules", "Trắc nghiệm nhanh kiến thức", LocalDateTime.now().plusDays(4), 15);
        createExamIfNotExist(course4, "Kiểm tra Kiến trúc Hệ thống", "Phân tích và vẽ sơ đồ thiết kế kiến trúc", LocalDateTime.now().plusDays(25), 90);

        // 9. SEED SCHEDULES
        createScheduleIfNotExist(course1, teacher1, "Lịch học C++ - Thứ 2", "Lecture", 2, LocalTime.of(7, 30), LocalTime.of(11, 30), "Phòng E3.1", "#3B82F6");
        createScheduleIfNotExist(course2, teacher2, "Lịch học Java - Thứ 3", "Lecture", 3, LocalTime.of(13, 0), LocalTime.of(17, 0), "Phòng E4.2", "#10B981");
        createScheduleIfNotExist(course3, teacher1, "Thực hành NestJS - Thứ 4", "Lab", 4, LocalTime.of(7, 30), LocalTime.of(11, 30), "Phòng Máy 5", "#F59E0B");
        createScheduleIfNotExist(course4, teacher2, "Lý thuyết Kiến trúc - Thứ 5", "Lecture", 5, LocalTime.of(13, 0), LocalTime.of(17, 0), "Phòng B2.2", "#EF4444");

        // 10. SEED DISCUSSIONS
        createDiscussionIfNotExist(course1, student1, "Lỗi giải phóng vùng nhớ con trỏ", "Mọi người cho mình hỏi tại sao dùng delete[] bị lỗi crash bộ nhớ ạ?");
        createDiscussionIfNotExist(course1, teacher1, "Thông báo dời lịch học tuần sau", "Tuần sau thầy bận đi công tác nên lớp C++ sẽ chuyển sang học online nhé.");
        createDiscussionIfNotExist(course2, student2, "Xin tài liệu học Spring Security", "Bạn nào có repo mẫu hoặc chuỗi bài viết dễ hiểu về JWT trong Spring 6 không?");
        createDiscussionIfNotExist(course3, student3, "Khác biệt giữa Dependency Injection của NestJS và Spring", "Em thấy hai bên đều xài DI nhưng cách đăng ký Module có chút khác nhau.");

        log.info("=== HOÀN THÀNH QUY TRÌNH SEED DỮ LIỆU ===");
    }

    private User createOrUpdateUser(String name, String email, String password, String role, String codeId, String phone) {
        Optional<User> existingUser = userRepository.findByEmail(email);
        if (existingUser.isPresent()) {
            User user = existingUser.get();
            if (!password.equals(user.getPassword())) {
                user.setPassword(password);
                user = userRepository.save(user);
                log.info("[Seed] Cập nhật mật khẩu cho User: {}", email);
            }
            return user;
        }
        User user = User.builder()
                .name(name).email(email).password(password)
                .role(role).status("active").codeId(codeId).phone(phone)
                .build();
        User saved = userRepository.save(user);
        log.info("[Seed] Tạo mới User thành công: {}", email);
        return saved;
    }

    private CourseClass createClassIfNotExist(String name, String semester, User instructor) {
        return courseClassRepository.findByNameAndSemester(name, semester).orElseGet(() -> {
            CourseClass courseClass = CourseClass.builder()
                    .name(name).semester(semester).instructor(instructor)
                    .build();
            CourseClass saved = courseClassRepository.save(courseClass);
            log.info("[Seed] Tạo mới Lớp học: {}", name);
            return saved;
        });
    }

    private void enrollStudents(CourseClass courseClass, List<User> students) {
        for (User student : students) {
            ClassMemberId id = new ClassMemberId(courseClass.getId(), student.getId());
            if (!classMemberRepository.existsById(id)) {
                ClassMember member = ClassMember.builder()
                        .id(id)
                        .courseClass(courseClass)
                        .student(student)
                        .build();
                classMemberRepository.save(member);
            }
        }
        log.info("[Seed] Đã thêm học viên vào lớp: {}", courseClass.getName());
    }

    private Course createCourseIfNotExist(CourseClass courseClass, String name, String description) {
        return courseRepository.findByNameAndCourseClassId(name, courseClass.getId()).orElseGet(() -> {
            Course course = Course.builder()
                    .courseClass(courseClass).name(name).description(description)
                    .build();
            Course saved = courseRepository.save(course);
            log.info("[Seed] Tạo mới Khóa học: {}", name);
            return saved;
        });
    }

    private CourseChapter createChapterIfNotExist(Course course, String name, int sortOrder) {
        return courseChapterRepository.findByNameAndCourseId(name, course.getId()).orElseGet(() -> {
            CourseChapter chapter = CourseChapter.builder()
                    .course(course).name(name).sortOrder(sortOrder)
                    .build();
            CourseChapter saved = courseChapterRepository.save(chapter);
            log.info("[Seed] Tạo mới Chương: {}", name);
            return saved;
        });
    }

    private void createMaterialIfNotExist(CourseChapter chapter, String name, String type, String url, String size) {
        courseMaterialRepository.findByNameAndChapterId(name, chapter.getId()).ifPresentOrElse(
            m -> {},
            () -> {
                CourseMaterial material = CourseMaterial.builder()
                        .chapter(chapter).name(name).type(type).url(url).size(size)
                        .build();
                courseMaterialRepository.save(material);
                log.info("[Seed] Tạo mới Tài liệu: {}", name);
            }
        );
    }

    private void createAssignmentIfNotExist(Course course, String name, String description, LocalDateTime dueDate) {
        assignmentRepository.findByNameAndCourseId(name, course.getId()).ifPresentOrElse(
            a -> {},
            () -> {
                Assignment assignment = Assignment.builder()
                        .course(course).name(name).description(description)
                        .dueDate(dueDate).maxScore(new BigDecimal("10.00"))
                        .build();
                assignmentRepository.save(assignment);
                log.info("[Seed] Tạo mới Bài tập: {}", name);
            }
        );
    }

    private void createExamIfNotExist(Course course, String name, String description, LocalDateTime date, int duration) {
        examRepository.findByNameAndCourseId(name, course.getId()).ifPresentOrElse(
            e -> {},
            () -> {
                Exam exam = Exam.builder()
                        .course(course).name(name).description(description)
                        .date(date).duration(duration).totalPoints(new BigDecimal("10.00"))
                        .status("upcoming")
                        .build();
                examRepository.save(exam);
                log.info("[Seed] Tạo mới Lịch thi: {}", name);
            }
        );
    }

    private void createScheduleIfNotExist(Course course, User instructor, String title, String type, int dayOfWeek, LocalTime startTime, LocalTime endTime, String room, String color) {
        scheduleRepository.findByTitleAndCourseId(title, course.getId()).ifPresentOrElse(
            s -> {},
            () -> {
                Schedule schedule = Schedule.builder()
                        .course(course).instructor(instructor).title(title).type(type)
                        .dayOfWeek(dayOfWeek).startTime(startTime).endTime(endTime)
                        .room(room).color(color)
                        .build();
                scheduleRepository.save(schedule);
                log.info("[Seed] Tạo mới Thời khóa biểu: {}", title);
            }
        );
    }

    private void createDiscussionIfNotExist(Course course, User author, String title, String content) {
        discussionRepository.findByTitleAndCourseId(title, course.getId()).ifPresentOrElse(
            d -> {},
            () -> {
                Discussion discussion = Discussion.builder()
                        .course(course).author(author).title(title).content(content)
                        .build();
                discussionRepository.save(discussion);
                log.info("[Seed] Tạo mới Thảo luận: {}", title);
            }
        );
    }
}
