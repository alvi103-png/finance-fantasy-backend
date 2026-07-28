package com.financefantasy.backend.service;

import com.financefantasy.backend.dto.request.LoginRequest;
import com.financefantasy.backend.dto.request.RegisterRequest;
import com.financefantasy.backend.dto.response.AuthResponse;
import com.financefantasy.backend.dto.response.UserProfileResponse;

public interface UserService {
    AuthResponse register(RegisterRequest request);
    AuthResponse login(LoginRequest request);
    UserProfileResponse getProfile(String email);
    void deleteAccount(String email);
}
