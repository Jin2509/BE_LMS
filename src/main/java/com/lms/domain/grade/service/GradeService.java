package com.lms.domain.grade.service;

import com.lms.domain.grade.dto.CourseGrade;
import com.lms.domain.grade.dto.StudentGradeUpdate;
import com.lms.domain.grade.dto.UserGrade;

import java.util.List;

public interface GradeService {
    List<UserGrade> getMyGrades(Integer studentId, String query, String type);
    List<CourseGrade> getGradesByClass(Integer classId);
    void updateGrade(Integer classId, StudentGradeUpdate update);
}
