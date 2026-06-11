package com.lms.domain.dashboard.service;

import com.lms.domain.dashboard.dto.AdminDashboardDto;
import com.lms.domain.dashboard.dto.StudentDashboardDto;
import com.lms.domain.dashboard.dto.TeacherDashboardDto;
import com.lms.domain.dashboard.service.DashBoardService;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;

@Service
public class DashBoardServiceImpl implements DashBoardService {

    @Override
    public AdminDashboardDto getAdminStats() {

        List<AdminDashboardDto.ActivityLog> activities = Arrays.asList(
                AdminDashboardDto.ActivityLog.builder()
                        .id("1").action("Tạo khóa học mới \"Advanced React Patterns\"")
                        .user("Dr. Sarah Smith").timestamp("2026-03-25 10:30").type("course").build(),
                AdminDashboardDto.ActivityLog.builder()
                        .id("2").action("Đăng ký học viên mới")
                        .user("Alex Johnson").timestamp("2026-03-25 09:15").type("user").build(),
                AdminDashboardDto.ActivityLog.builder()
                        .id("3").action("Nộp bài tập \"React Hooks Exercise\"")
                        .user("Emma Wilson").timestamp("2026-03-25 08:45").type("assignment").build(),
                AdminDashboardDto.ActivityLog.builder()
                        .id("4").action("Chấm điểm bài tập")
                        .user("Prof. John Anderson").timestamp("2026-03-24 16:20").type("assignment").build(),
                AdminDashboardDto.ActivityLog.builder()
                        .id("5").action("Cập nhật nội dung khóa học")
                        .user("Dr. Lisa Chen").timestamp("2026-03-24 14:10").type("course").build(),
                AdminDashboardDto.ActivityLog.builder()
                        .id("6").action("Đăng ký học viên mới")
                        .user("James Wilson").timestamp("2026-03-24 11:30").type("user").build(),
                AdminDashboardDto.ActivityLog.builder()
                        .id("7").action("Tạo bài tập mới")
                        .user("Dr. Sarah Smith").timestamp("2026-03-24 09:00").type("assignment").build(),
                AdminDashboardDto.ActivityLog.builder()
                        .id("8").action("Hoàn thành khóa học \"Introduction to JavaScript\"")
                        .user("Sophia Martinez").timestamp("2026-03-23 18:45").type("course").build()
        );

        List<AdminDashboardDto.SystemHealth> healthList = Arrays.asList(
                AdminDashboardDto.SystemHealth.builder()
                        .serviceName("Web Server").status("online").message("Hoạt động bình thường").build(),
                AdminDashboardDto.SystemHealth.builder()
                        .serviceName("Database").status("online").message("Hoạt động bình thường").build(),
                AdminDashboardDto.SystemHealth.builder()
                        .serviceName("Storage").status("online").message("75% còn trống").build(),
                AdminDashboardDto.SystemHealth.builder()
                        .serviceName("API").status("online").message("Hoạt động bình thường").build()
        );

        return AdminDashboardDto.builder()
                .totalUsers(520)
                .totalStudents(487)
                .totalTeachers(33)
                .totalCourses(125)
                .activeCourses(98)
                .pendingAssignments(178)
                .monthlyGrowth(12.5)
                .recentActivities(activities)
                .systemHealthList(healthList)
                .build();
    }

    @Override
    public TeacherDashboardDto getTeacherStats(Long teacherId) {

        List<TeacherDashboardDto.MonthlyProgress> monthlyProgress = Arrays.asList(
                TeacherDashboardDto.MonthlyProgress.builder()
                        .id("jan").month("Jan").students(120).assignments(45).exams(12).build(),
                TeacherDashboardDto.MonthlyProgress.builder()
                        .id("feb").month("Feb").students(135).assignments(52).exams(15).build(),
                TeacherDashboardDto.MonthlyProgress.builder()
                        .id("mar").month("Mar").students(142).assignments(58).exams(18).build(),
                TeacherDashboardDto.MonthlyProgress.builder()
                        .id("apr").month("Apr").students(148).assignments(61).exams(20).build(),
                TeacherDashboardDto.MonthlyProgress.builder()
                        .id("may").month("May").students(153).assignments(67).exams(22).build(),
                TeacherDashboardDto.MonthlyProgress.builder()
                        .id("jun").month("Jun").students(156).assignments(73).exams(25).build()
        );

        List<TeacherDashboardDto.CourseInfo> myCourses = Arrays.asList(
                TeacherDashboardDto.CourseInfo.builder()
                        .id(1L).title("Lập trình Web với React").category("Web Development")
                        .image("https://images.unsplash.com/photo-1633356122544-f134324a6cee?w=400")
                        .totalLessons(24).totalStudents(52).build(),
                TeacherDashboardDto.CourseInfo.builder()
                        .id(2L).title("JavaScript Nâng cao").category("Programming")
                        .image("https://images.unsplash.com/photo-1579468118864-1b9ea3c0db4a?w=400")
                        .totalLessons(18).totalStudents(45).build(),
                TeacherDashboardDto.CourseInfo.builder()
                        .id(3L).title("TypeScript Fundamentals").category("Programming")
                        .image("https://images.unsplash.com/photo-1516116216624-53e697fedbea?w=400")
                        .totalLessons(20).totalStudents(38).build()
        );

        List<TeacherDashboardDto.CourseStats> courseStatsList = Arrays.asList(
                TeacherDashboardDto.CourseStats.builder()
                        .id(1L).title("Lập trình Web với React").totalStudents(52).completedStudents(38)
                        .assignments(TeacherDashboardDto.AssignmentStatus.builder()
                                .onTime(42).late(8).notSubmitted(2).build())
                        .exams(TeacherDashboardDto.ExamStatus.builder()
                                .participated(48).total(52).build())
                        .image("https://images.unsplash.com/photo-1633356122544-f134324a6cee?w=400").build(),
                TeacherDashboardDto.CourseStats.builder()
                        .id(2L).title("JavaScript Nâng cao").totalStudents(45).completedStudents(32)
                        .assignments(TeacherDashboardDto.AssignmentStatus.builder()
                                .onTime(38).late(5).notSubmitted(2).build())
                        .exams(TeacherDashboardDto.ExamStatus.builder()
                                .participated(42).total(45).build())
                        .image("https://images.unsplash.com/photo-1579468118864-1b9ea3c0db4a?w=400").build(),
                TeacherDashboardDto.CourseStats.builder()
                        .id(3L).title("TypeScript Fundamentals").totalStudents(38).completedStudents(28)
                        .assignments(TeacherDashboardDto.AssignmentStatus.builder()
                                .onTime(32).late(4).notSubmitted(2).build())
                        .exams(TeacherDashboardDto.ExamStatus.builder()
                                .participated(35).total(38).build())
                        .image("https://images.unsplash.com/photo-1516116216624-53e697fedbea?w=400").build()
        );

        return TeacherDashboardDto.builder()
                .totalStudents(156)
                .activeCourses(8)
                .pendingGrading(23)
                .averageScore("87%")
                .monthlyProgressList(monthlyProgress)
                .myCourses(myCourses)
                .courseStatsList(courseStatsList)
                .build();
    }

    @Override
    public StudentDashboardDto getStudentStats(Long studentId) {

        List<StudentDashboardDto.ContributionData> contributionData = new ArrayList<>();
        Random random = new Random(studentId);
        LocalDate today = LocalDate.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");

        for (int i = 364; i >= 0; i--) {
            LocalDate date = today.minusDays(i);
            int count = random.nextDouble() > 0.7 ? random.nextInt(8) : 0;
            contributionData.add(
                    StudentDashboardDto.ContributionData.builder()
                            .date(date.format(formatter))
                            .count(count)
                            .build()
            );
        }

        List<StudentDashboardDto.WeeklyStats> weeklyStats = Arrays.asList(
                StudentDashboardDto.WeeklyStats.builder().id("mon").name("Mon").hours(3.5).build(),
                StudentDashboardDto.WeeklyStats.builder().id("tue").name("Tue").hours(2.8).build(),
                StudentDashboardDto.WeeklyStats.builder().id("wed").name("Wed").hours(4.2).build(),
                StudentDashboardDto.WeeklyStats.builder().id("thu").name("Thu").hours(3.1).build(),
                StudentDashboardDto.WeeklyStats.builder().id("fri").name("Fri").hours(2.5).build(),
                StudentDashboardDto.WeeklyStats.builder().id("sat").name("Sat").hours(5.0).build(),
                StudentDashboardDto.WeeklyStats.builder().id("sun").name("Sun").hours(4.5).build()
        );

        return StudentDashboardDto.builder()
                .enrolledCourses(4)
                .inProgressCourses(3)
                .averageScore("90%")
                .totalHours("48h")
                .contributionData(contributionData)
                .weeklyStats(weeklyStats)
                .build();
    }
}