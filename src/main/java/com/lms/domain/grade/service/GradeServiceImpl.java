package com.lms.domain.grade.service;

import com.lms.domain.assignment.entity.Submission;
import com.lms.domain.assignment.repository.SubmissionRepository;
import com.lms.domain.course.entity.Course;
import com.lms.domain.course.repository.CourseRepository;
import com.lms.domain.exam.entity.ExamSubmission;
import com.lms.domain.exam.repository.ExamSubmissionRepository;
import com.lms.domain.grade.dto.CourseGrade;
import com.lms.domain.grade.dto.StudentGradeUpdate;
import com.lms.domain.grade.dto.UserGrade;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class GradeServiceImpl implements GradeService {

    private final SubmissionRepository submissionRepository;
    private final ExamSubmissionRepository examSubmissionRepository;
    private final CourseRepository courseRepository;
    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    @Override
    public List<UserGrade> getMyGrades(Integer studentId, String query, String type) {
        List<UserGrade> grades = new ArrayList<>();

        // Add assignment grades
        if (type == null || type.equals("Bài tập")) {
            List<Submission> submissions = submissionRepository.findByStudentId(studentId);
            for (Submission submission : submissions) {
                Course course = submission.getAssignment().getCourse();
                String courseName = course.getName();
                String lowerQuery = query != null ? query.toLowerCase() : "";

                if (query != null && !query.isEmpty()) {
                    if (!submission.getAssignment().getName().toLowerCase().contains(lowerQuery)
                            && !courseName.toLowerCase().contains(lowerQuery)) {
                        continue;
                    }
                }

                grades.add(UserGrade.builder()
                        .id(submission.getId())
                        .name(submission.getAssignment().getName())
                        .course(courseName)
                        .type("Bài tập")
                        .score(submission.getGrade())
                        .date(submission.getSubmittedAt() != null ? submission.getSubmittedAt().format(DATE_FORMATTER) : "")
                        .build());
            }
        }

        // Add exam grades
        if (type == null || type.equals("Bài thi")) {
            List<ExamSubmission> examSubmissions = examSubmissionRepository.findByStudentId(studentId);
            for (ExamSubmission examSubmission : examSubmissions) {
                Course course = examSubmission.getExam().getCourse();
                String courseName = course.getName();
                String lowerQuery = query != null ? query.toLowerCase() : "";

                if (query != null && !query.isEmpty()) {
                    if (!examSubmission.getExam().getName().toLowerCase().contains(lowerQuery)
                            && !courseName.toLowerCase().contains(lowerQuery)) {
                        continue;
                    }
                }

                grades.add(UserGrade.builder()
                        .id(examSubmission.getId())
                        .name(examSubmission.getExam().getName())
                        .course(courseName)
                        .type("Bài thi")
                        .score(examSubmission.getScore())
                        .date(examSubmission.getSubmittedAt() != null ? examSubmission.getSubmittedAt().format(DATE_FORMATTER) : "")
                        .build());
            }
        }

        return grades;
    }

    @Override
    public List<CourseGrade> getGradesByClass(Integer classId) {
        List<Course> courses = courseRepository.findByCourseClassId(classId);
        List<CourseGrade> courseGrades = new ArrayList<>();

        for (Course course : courses) {
            CourseGrade courseGrade = CourseGrade.builder()
                    .courseId(course.getId())
                    .courseName(course.getName())
                    .assignments(BigDecimal.ZERO)
                    .midterm(BigDecimal.ZERO)
                    .finalExam(BigDecimal.ZERO)
                    .participation(BigDecimal.TEN)
                    .gpa(BigDecimal.ZERO)
                    .build();
            courseGrades.add(courseGrade);
        }

        return courseGrades;
    }

    @Override
    @Transactional
    public void updateGrade(Integer classId, StudentGradeUpdate update) {
        // TODO: Implement actual grade update logic
    }
}


