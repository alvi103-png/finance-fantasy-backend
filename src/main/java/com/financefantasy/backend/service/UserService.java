package com.financefantasy.backend.service;

import com.financefantasy.backend.dto.request.LoginRequest;
import com.financefantasy.backend.dto.request.RegisterRequest;
import com.financefantasy.backend.dto.response.AuthResponse;

public interface UserService {
    AuthResponse register(RegisterRequest request);
    AuthResponse login(LoginRequest request);
}
