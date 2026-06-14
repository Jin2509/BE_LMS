package com.lms.config;

import com.lms.domain.assignment.entity.Assignment;
import com.lms.domain.assignment.entity.AssignmentAttachment;
import com.lms.domain.assignment.entity.Submission;
import com.lms.domain.assignment.repository.AssignmentAttachmentRepository;
import com.lms.domain.assignment.repository.AssignmentRepository;
import com.lms.domain.assignment.repository.SubmissionRepository;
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
import com.lms.domain.discussion.entity.DiscussionLike;
import com.lms.domain.discussion.entity.DiscussionLikeId;
import com.lms.domain.discussion.entity.DiscussionReply;
import com.lms.domain.discussion.repository.DiscussionLikeRepository;
import com.lms.domain.discussion.repository.DiscussionReplyRepository;
import com.lms.domain.discussion.repository.DiscussionRepository;
import com.lms.domain.exam.entity.Exam;
import com.lms.domain.exam.entity.ExamAnswer;
import com.lms.domain.exam.entity.ExamAttachment;
import com.lms.domain.exam.entity.ExamQuestion;
import com.lms.domain.exam.entity.ExamSubmission;
import com.lms.domain.exam.repository.ExamAnswerRepository;
import com.lms.domain.exam.repository.ExamAttachmentRepository;
import com.lms.domain.exam.repository.ExamQuestionRepository;
import com.lms.domain.exam.repository.ExamSubmissionRepository;
import com.lms.domain.exam.repository.ExamRepository;
import com.lms.domain.schedule.entity.Schedule;
import com.lms.domain.schedule.repository.ScheduleRepository;
import com.lms.domain.user.entity.Role;
import com.lms.domain.user.entity.User;
import com.lms.domain.user.repository.RoleRepository;
import com.lms.domain.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;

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
    private final AssignmentAttachmentRepository assignmentAttachmentRepository;
    private final SubmissionRepository submissionRepository;
    private final ExamRepository examRepository;
    private final ExamAttachmentRepository examAttachmentRepository;
    private final ExamQuestionRepository examQuestionRepository;
    private final ExamSubmissionRepository examSubmissionRepository;
    private final ExamAnswerRepository examAnswerRepository;
    private final ScheduleRepository scheduleRepository;
    private final DiscussionRepository discussionRepository;
    private final DiscussionReplyRepository discussionReplyRepository;
    private final DiscussionLikeRepository discussionLikeRepository;
    private final ClassMemberRepository classMemberRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    @Transactional
    public void run(String... args) {
        // ĐÃ SỬA: Tạm thời khóa Master check để ép buộc hệ thống dọn sạch bộ data chữ thường cũ bị lỗi
        // if (userRepository.findByEmail("admin@lms.com").isPresent()) {
        //     log.info("[Seed] Database already has initial data, skipping seeding.");
        //     return;
        // }

        log.info("=== Starting database cleanup ===");
        clearDatabase();

        log.info("=== Starting data seed ===");
        String encodedPassword = passwordEncoder.encode("123456");

        // 1. Seed Roles (Đã sửa thành IN HOA chuẩn Spring Security)
        createRole("ADMIN");
        createRole("TEACHER");
        createRole("STUDENT");

        // 2. Seed Users (Đã sửa toàn bộ Role sang IN HOA)
        createUser("Admin System", "admin@lms.com", encodedPassword, "ADMIN", "AD001", "0900000000");
        User student1 = createUser("Nguyen Van A", "nva@student.com", encodedPassword, "STUDENT", "SV001", "0912345678");
        User student2 = createUser("Le Thi C", "ltc@student.com", encodedPassword, "STUDENT", "SV002", "0912345679");
        User student3 = createUser("Hoang Van E", "hve@student.com", encodedPassword, "STUDENT", "SV003", "0934567890");
        User teacher1 = createUser("Tran Van B", "tvb@teacher.com", encodedPassword, "TEACHER", "GV001", "0987654321");
        User teacher2 = createUser("Pham Van D", "pvd@teacher.com", encodedPassword, "TEACHER", "GV002", "0923456789");

        // 2. Seed Classes
        CourseClass class1 = createClass("Lớp Lập trình C++ Cơ bản", "Học kỳ 1 - 2026", teacher1);
        CourseClass class2 = createClass("Lớp Java nâng cao", "Học kỳ 1 - 2026", teacher2);

        // 3. Enroll Members
        enrollStudents(class1, List.of(student1, student2, student3));
        enrollStudents(class2, List.of(student1, student2));

        // 4. Seed Courses
        Course course1 = createCourse(class1, "Khóa học C++ Cơ bản", "Cung cấp kiến thức nền tảng về C++");
        Course course2 = createCourse(class2, "Khóa học Java nâng cao", "Học Java cho lập trình viên hướng đối tượng chuyên sâu");

        // 5. Seed Course Chapters
        CourseChapter ch1 = createChapter(course1, "Chương 1: Biến và kiểu dữ liệu", 1);
        createChapter(course1, "Chương 2: Vòng lặp và điều kiện", 2);

        // 6. Seed Course Materials
        createMaterial(ch1, "Bài giảng Biến và kiểu dữ liệu", "pdf", "/files/chuong1.pdf", "2MB");
        createMaterial(ch1, "Video hướng dẫn thực hành", "video", "/videos/chuong1.mp4", "150MB");

        // 7. Seed Assignments
        Assignment as1 = createAssignment(course1, "Bài tập Lab 1: Cấu trúc điều kiện", "Nộp file .cpp giải bài tập chương 1 & 2", LocalDateTime.now().plusDays(7));
        createAssignment(course2, "Assignment 1: Spring Boot REST API", "Tạo các CRUD cơ bản cho ứng dụng", LocalDateTime.now().plusDays(10));

        // 8. Seed Assignment Attachments
        createAssignmentAttachment(as1, "Đề bài Lab 1 chi tiết.pdf", "/files/assignments/de_lab1.pdf", "450KB");
        createAssignmentAttachment(as1, "Template code mẫu.zip", "/files/assignments/template_lab1.zip", "1.2MB");

        // 9. Seed Submissions
        createSubmission(as1, student1, "/files/submissions/sv001_lab1.cpp", "Em nộp bài muộn 5p do mạng lỗi ạ", new BigDecimal("8.50"), "Code chạy tốt, cần tối ưu vòng lặp.");
        createSubmission(as1, student2, "/files/submissions/sv002_lab1.cpp", "Bài làm đầy đủ câu hỏi nâng cao.", new BigDecimal("10.00"), "Rất tốt! Khai báo biến chuẩn.");

        // 10. Seed Exams
        Exam exam1 = createExam(course1, "Kiểm tra giữa kỳ C++", "Thi trắc nghiệm kết hợp tự luận", LocalDateTime.now().plusDays(20), 60);

        // 11. Seed Exam Attachments
        createExamAttachment(exam1, "Đề bài mẫu giữa kỳ C++.pdf", "/files/exams/de_mau_cpp.pdf", "500KB");
        createExamAttachment(exam1, "Bảng công thức tham khảo.docx", "/files/exams/cong_thuc_cpp.docx", "250KB");

        // 12. Seed Exam Questions
        ExamQuestion q1 = createQuestion(exam1, "Độ rộng của kiểu dữ liệu 'int' trong C++ thông thường là bao nhiêu byte?", "multiple_choice", new BigDecimal("2.00"));
        ExamQuestion q2 = createQuestion(exam1, "Phân biệt vùng nhớ Stack và Heap. Cho ví dụ minh họa.", "essay", new BigDecimal("8.00"));

        // 13. Seed Exam Submissions
        ExamSubmission exSub1 = createExamSubmission(exam1, student1, new BigDecimal("9.00"), true);

        // 14. Seed Exam Answers
        createExamAnswer(exSub1, q1, "4 bytes", null, new BigDecimal("2.00"), "Chính xác.");
        createExamAnswer(exSub1, q2, "Stack cấp phát tự động khi vào hàm... Heap dùng new/delete...", "/files/exams/ans_q2.txt", new BigDecimal("7.00"), "Ý thuyết đầy đủ, ví dụ chưa rõ ràng.");

        // 15. Seed Discussions
        Discussion disc1 = createDiscussion(course1, student1, "Lỗi giải phóng vùng nhớ con trỏ", "Mọi người cho mình hỏi tại sao dùng delete[] bị lỗi crash bộ nhớ ạ?");

        // 16. Seed Discussion Replies
        createReply(disc1, teacher1, "Do em chưa cấp phát mảng bằng lệnh new[] tương ứng, hoặc đã lỡ delete nó trước đó rồi.");
        createReply(disc1, student2, "Bạn thử kiểm tra lại xem có gán con trỏ chạy đi chỗ khác trước khi gọi delete không nhé.");

        // 17. Seed Discussion Likes
        createDiscussionLike(student2, disc1.getId(), "discussion");
        createDiscussionLike(student3, disc1.getId(), "discussion");

        // 18. Seed Schedules
        createSchedule(course1, teacher1, "Lịch học C++ - Thứ 2", "Lecture", 2, LocalTime.of(7, 30), LocalTime.of(11, 30), "Phòng E3.1", "#3B82F6");

        log.info("=== Data seed completed ===");
    }

    private void clearDatabase() {
        discussionLikeRepository.deleteAllInBatch();
        discussionReplyRepository.deleteAllInBatch();
        discussionRepository.deleteAllInBatch();

        examAnswerRepository.deleteAllInBatch();
        examSubmissionRepository.deleteAllInBatch();
        examQuestionRepository.deleteAllInBatch();
        examAttachmentRepository.deleteAllInBatch();
        examRepository.deleteAllInBatch();

        submissionRepository.deleteAllInBatch();
        assignmentAttachmentRepository.deleteAllInBatch();
        assignmentRepository.deleteAllInBatch();

        scheduleRepository.deleteAllInBatch();
        courseMaterialRepository.deleteAllInBatch();
        courseChapterRepository.deleteAllInBatch();
        courseRepository.deleteAllInBatch();
        classMemberRepository.deleteAllInBatch();
        courseClassRepository.deleteAllInBatch();
        userRepository.deleteAllInBatch();
        roleRepository.deleteAllInBatch();
        log.info("[Cleanse] Successfully cleared all database tables.");
    }

    private User createUser(String name, String email, String password, String role, String codeId, String phone) {
        return userRepository.save(User.builder()
                .name(name)
                .email(email)
                .password(password)
                .role(role)
                .status("active")
                .codeId(codeId)
                .phone(phone)
                .build());
    }

    private CourseClass createClass(String name, String semester, User instructor) {
        return courseClassRepository.save(CourseClass.builder()
                .name(name)
                .semester(semester)
                .instructor(instructor)
                .build());
    }

    private void enrollStudents(CourseClass courseClass, List<User> students) {
        for (User student : students) {
            ClassMemberId id = new ClassMemberId(courseClass.getId(), student.getId());
            classMemberRepository.save(ClassMember.builder()
                    .id(id)
                    .courseClass(courseClass)
                    .student(student)
                    .build());
        }
    }

    private Course createCourse(CourseClass courseClass, String name, String description) {
        return courseRepository.save(Course.builder()
                .courseClass(courseClass)
                .name(name)
                .description(description)
                .build());
    }

    private CourseChapter createChapter(Course course, String name, int sortOrder) {
        return courseChapterRepository.save(CourseChapter.builder()
                .course(course)
                .name(name)
                .sortOrder(sortOrder)
                .build());
    }

    private void createMaterial(CourseChapter chapter, String name, String type, String url, String size) {
        courseMaterialRepository.save(CourseMaterial.builder()
                .chapter(chapter)
                .name(name)
                .type(type)
                .url(url)
                .size(size)
                .build());
    }

    private Assignment createAssignment(Course course, String name, String description, LocalDateTime dueDate) {
        return assignmentRepository.save(Assignment.builder()
                .course(course)
                .name(name)
                .description(description)
                .dueDate(dueDate)
                .maxScore(new BigDecimal("10.00"))
                .build());
    }

    private void createAssignmentAttachment(Assignment assignment, String name, String url, String size) {
        assignmentAttachmentRepository.save(AssignmentAttachment.builder()
                .assignment(assignment)
                .name(name)
                .url(url)
                .size(size)
                .build());
    }

    private Role createRole(String name) {
        return roleRepository.findByName(name)
                .orElseGet(() -> roleRepository.save(Role.builder().name(name).build()));
    }

    private void createSubmission(Assignment assignment, User student, String fileUrl, String note, BigDecimal grade, String feedback) {
        submissionRepository.save(Submission.builder()
                .assignment(assignment)
                .student(student)
                .fileUrl(fileUrl)
                .note(note)
                .grade(grade)
                .feedback(feedback)
                .status("graded")
                .build());
    }

    private Exam createExam(Course course, String name, String description, LocalDateTime date, int duration) {
        return examRepository.save(Exam.builder()
                .course(course)
                .name(name)
                .description(description)
                .date(date)
                .duration(duration)
                .totalPoints(new BigDecimal("10.00"))
                .status("upcoming")
                .build());
    }

    private void createExamAttachment(Exam exam, String name, String url, String size) {
        examAttachmentRepository.save(ExamAttachment.builder()
                .exam(exam)
                .name(name)
                .url(url)
                .size(size)
                .build());
    }

    private ExamQuestion createQuestion(Exam exam, String text, String type, BigDecimal points) {
        return examQuestionRepository.save(ExamQuestion.builder()
                .exam(exam)
                .text(text)
                .type(type)
                .points(points)
                .build());
    }

    private ExamSubmission createExamSubmission(Exam exam, User student, BigDecimal score, boolean passed) {
        return examSubmissionRepository.save(ExamSubmission.builder()
                .exam(exam)
                .student(student)
                .score(score)
                .passed(passed)
                .build());
    }

    private void createExamAnswer(ExamSubmission submission, ExamQuestion question, String answerText, String fileUrl, BigDecimal score, String feedback) {
        examAnswerRepository.save(ExamAnswer.builder()
                .submission(submission)
                .question(question)
                .answerText(answerText)
                .fileUrl(fileUrl)
                .score(score)
                .feedback(feedback)
                .build());
    }

    private Discussion createDiscussion(Course course, User author, String title, String content) {
        return discussionRepository.save(Discussion.builder()
                .course(course)
                .author(author)
                .title(title)
                .content(content)
                .build());
    }

    private void createReply(Discussion discussion, User author, String content) {
        discussionReplyRepository.save(DiscussionReply.builder()
                .discussion(discussion)
                .author(author)
                .content(content)
                .build());
    }

    private void createDiscussionLike(User user, Integer targetId, String targetType) {
        DiscussionLikeId id = new DiscussionLikeId(user.getId(), targetId, targetType);
        discussionLikeRepository.save(DiscussionLike.builder()
                .id(id)
                .user(user)
                .build());
    }

    private void createSchedule(Course course, User instructor, String title, String type, int dayOfWeek, LocalTime startTime, LocalTime endTime, String room, String color) {
        scheduleRepository.save(Schedule.builder()
                .course(course)
                .instructor(instructor)
                .title(title)
                .type(type)
                .dayOfWeek(dayOfWeek)
                .startTime(startTime)
                .endTime(endTime)
                .room(room)
                .color(color)
                .build());
    }
}