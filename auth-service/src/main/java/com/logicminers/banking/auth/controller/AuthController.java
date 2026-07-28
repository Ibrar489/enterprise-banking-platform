package com.logicminers.banking.auth.controller;

import com.logicminers.banking.auth.dto.request.LoginRequest;
import com.logicminers.banking.auth.dto.request.LogoutRequest;
import com.logicminers.banking.auth.dto.request.RefreshTokenRequest;
import com.logicminers.banking.auth.dto.request.RegisterRequest;
import com.logicminers.banking.auth.dto.response.AuthenticationResponse;
import com.logicminers.banking.auth.dto.response.RegisterResponse;
import com.logicminers.banking.auth.dto.response.UserProfileResponse;
import com.logicminers.banking.auth.security.UserPrincipal;
import com.logicminers.banking.auth.service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/auth")

@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/register")
    public ResponseEntity<RegisterResponse> register( @Valid @RequestBody RegisterRequest request) {
        RegisterResponse response = authService.register(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PostMapping("/login")
    public ResponseEntity<AuthenticationResponse> login(@Valid @RequestBody LoginRequest request) {
        AuthenticationResponse response = authService.login(request);
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @GetMapping("/me")
    public UserProfileResponse me(Authentication authentication) {

        UserPrincipal userPrincipal =
                (UserPrincipal) authentication.getPrincipal();

        return UserProfileResponse.builder()
                .userId(userPrincipal.getUserId())
                .email(userPrincipal.getEmail())
                .role(userPrincipal.getRole())
                .build();
    }

    @PostMapping("/refresh-token")
    public ResponseEntity<AuthenticationResponse> refreshToken(@Valid @RequestBody RefreshTokenRequest request) {
        AuthenticationResponse response = authService.refreshToken(request);
        return ResponseEntity.status(HttpStatus.OK).body(response);


    }
    @PostMapping("/logout")
    public ResponseEntity<String> logout(
            @RequestBody @Valid LogoutRequest request
    ) {

        authService.logout(request);

        return ResponseEntity.ok("Logout successful");
    }
}
