package com.lms.security;

public final class Roles {

    private Roles() {
    }

    public static final String ADMIN = "admin";
    public static final String TEACHER = "teacher";
    public static final String STUDENT = "student";

    // Cấu hình bao phủ cả viết hoa, viết thường, có ROLE_ và không có ROLE_ để không bao giờ bị lỗi ép chuỗi
    public static final String ADMIN_ONLY = "hasAnyAuthority('admin', 'ROLE_admin', 'ADMIN', 'ROLE_ADMIN')";
    public static final String TEACHER_ONLY = "hasAnyAuthority('teacher', 'instructor', 'ROLE_teacher', 'ROLE_instructor', 'TEACHER', 'ROLE_TEACHER')";
    public static final String ADMIN_OR_TEACHER = "hasAnyAuthority('admin', 'ROLE_admin', 'ADMIN', 'ROLE_ADMIN', 'teacher', 'instructor', 'ROLE_teacher', 'ROLE_instructor', 'TEACHER', 'ROLE_TEACHER')";
    public static final String ALL_ROLES = "hasAnyAuthority('admin', 'ROLE_admin', 'ADMIN', 'ROLE_ADMIN', 'teacher', 'instructor', 'ROLE_teacher', 'ROLE_instructor', 'TEACHER', 'ROLE_TEACHER', 'student', 'ROLE_student', 'STUDENT', 'ROLE_STUDENT')";
    public static final String AUTHENTICATED = "isAuthenticated()";
}