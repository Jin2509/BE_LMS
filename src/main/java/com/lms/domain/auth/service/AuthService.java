package com.lms.domain.auth.service;

import com.lms.domain.auth.dto.LoginRequest;
import com.lms.domain.auth.dto.LoginResponse;
import com.lms.domain.auth.dto.RefreshTokenRequest;
import com.lms.domain.auth.dto.RegisterRequest;

public interface AuthService {
    LoginResponse login(LoginRequest request);
    void register(RegisterRequest request);
    LoginResponse refreshToken(RefreshTokenRequest request);
}
