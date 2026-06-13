package com.lms.security;

public final class Roles {

    private Roles() {
    }

    public static final String ADMIN = "ADMIN";
    public static final String TEACHER = "TEACHER";
    public static final String STUDENT = "STUDENT";

    public static final String ADMIN_ONLY = "hasRole('ADMIN')";
    public static final String ADMIN_OR_TEACHER = "hasAnyRole('ADMIN', 'TEACHER')";
    public static final String ALL_ROLES = "hasAnyRole('ADMIN', 'TEACHER', 'STUDENT')";
    public static final String AUTHENTICATED = "isAuthenticated()";
}
