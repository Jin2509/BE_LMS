package com.lms.security;

public final class Roles {

    private Roles() {
    }

    public static final String ADMIN = "admin";
    public static final String TEACHER = "teacher";
    public static final String STUDENT = "student";

    // Dùng hasAuthority kiểm tra chính xác chuỗi "ROLE_..." viết thường từ CustomUserDetails
    public static final String ADMIN_ONLY = "hasAuthority('ROLE_admin')";
    public static final String ADMIN_OR_TEACHER = "hasAnyAuthority('ROLE_admin', 'ROLE_teacher')";
    public static final String ALL_ROLES = "hasAnyAuthority('ROLE_admin', 'ROLE_teacher', 'ROLE_student')";
    public static final String AUTHENTICATED = "isAuthenticated()";
}