package com.logicminers.banking.auth.service;

import com.logicminers.banking.auth.dto.request.LoginRequest;
import com.logicminers.banking.auth.dto.request.LogoutRequest;
import com.logicminers.banking.auth.dto.request.RefreshTokenRequest;
import com.logicminers.banking.auth.dto.request.RegisterRequest;
import com.logicminers.banking.auth.dto.response.AuthenticationResponse;
import com.logicminers.banking.auth.dto.response.RegisterResponse;

public interface AuthService {

    RegisterResponse register(RegisterRequest request);

    AuthenticationResponse login(LoginRequest request);

    AuthenticationResponse refreshToken(RefreshTokenRequest request);

    // Logout
    void logout(LogoutRequest request);
}