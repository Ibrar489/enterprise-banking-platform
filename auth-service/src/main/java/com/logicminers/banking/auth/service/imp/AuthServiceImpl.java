package com.logicminers.banking.auth.service.imp;

import com.logicminers.banking.auth.dto.request.LoginRequest;
import com.logicminers.banking.auth.dto.request.LogoutRequest;
import com.logicminers.banking.auth.dto.request.RefreshTokenRequest;
import com.logicminers.banking.auth.dto.request.RegisterRequest;
import com.logicminers.banking.auth.dto.response.AuthenticationResponse;
import com.logicminers.banking.auth.dto.response.RegisterResponse;
import com.logicminers.banking.auth.entity.RefreshToken;
import com.logicminers.banking.auth.entity.User;
import com.logicminers.banking.auth.enums.AccountStatus;
import com.logicminers.banking.auth.enums.Role;
import com.logicminers.banking.auth.exception.UserAlreadyExistsException;
import com.logicminers.banking.auth.repository.RefreshTokenRepository;
import com.logicminers.banking.auth.repository.UserRepository;
import com.logicminers.banking.auth.security.JwtService;
import com.logicminers.banking.auth.security.UserPrincipal;
import com.logicminers.banking.auth.service.AuthService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;
    private final RefreshTokenRepository refreshTokenRepository;

    @Override
    public RegisterResponse register(RegisterRequest request) {

        log.info("Register request received for email: {}", request.getEmail());

        validateDuplicateUser(request);

        User user = buildUser(request);

        User savedUser = saveUser(user);

        log.info("Saved user ID: {}", savedUser.getId());

        return buildResponse(savedUser);
    }

    /**
     * Step 1: Validate duplicate Email and Phone Number
     */
    private void validateDuplicateUser(RegisterRequest request) {

        log.info("Checking duplicate email");

        if (userRepository.existsByEmail(request.getEmail())) {
            throw new UserAlreadyExistsException("Email already exists");
        }

        log.info("Checking duplicate phone number");

        if (userRepository.existsByPhoneNumber(request.getPhoneNumber())) {
            throw new UserAlreadyExistsException("Phone number already exists");
        }
    }

    /**
     * Step 2: Build User Entity
     */
    private User buildUser(RegisterRequest request) {

        User user = new User();

        user.setFirstName(request.getFirstName());
        user.setLastName(request.getLastName());
        user.setEmail(request.getEmail());

        user.setPassword(passwordEncoder.encode(request.getPassword()));

        user.setPhoneNumber(request.getPhoneNumber());

        user.setAccountStatus(AccountStatus.ACTIVE);
        user.setEmailVerified(false);
        user.setRole(Role.CUSTOMER);
        user.setFailedLoginAttempts(0);

        return user;
    }

    /**
     * Step 3: Save User
     */
    private User saveUser(User user) {
        return userRepository.save(user);
    }

    /**
     * Step 4: Build Registration Response
     */
    private RegisterResponse buildResponse(User savedUser) {

        return RegisterResponse.builder()
                .success(true)
                .message("User registered successfully")
                .userId(savedUser.getId().toString())
                .build();
    }

    @Override
    public AuthenticationResponse login(LoginRequest request) {

        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getEmail(),
                        request.getPassword()
                )
        );

        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new RuntimeException("User not found"));

        UserPrincipal userPrincipal = new UserPrincipal(user);

        String accessToken = jwtService.generateToken(userPrincipal);

        String refreshToken = jwtService.generateRefreshToken(userPrincipal);

        // Save Refresh Token in Database
        RefreshToken refreshTokenEntity = RefreshToken.builder()
                .token(refreshToken)
                .user(user)
                .revoked(false)
                .createdAt(Instant.now())
                .expiresAt(
                        Instant.now().plusMillis(
                                jwtService.getRefreshTokenExpiration()
                        )
                )
                .build();

        refreshTokenRepository.save(refreshTokenEntity);

        return AuthenticationResponse.builder()
                .accessToken(accessToken)
                .refreshToken(refreshToken)
                .userId(user.getId())
                .email(user.getEmail())
                .role(user.getRole().name())
                .message("Login successful")
                .build();
    }
    @Override
    public AuthenticationResponse refreshToken(RefreshTokenRequest request) {

        // ==========================================================
        // STEP 1: Read the refresh token sent by the client.
        // ==========================================================
        String refreshToken = request.getRefreshToken();

        // ==========================================================
        // STEP 2: Verify that the refresh token exists in our
        // database. If it doesn't exist, reject the request.
        // ==========================================================
        RefreshToken storedToken = refreshTokenRepository
                .findByToken(refreshToken)
                .orElseThrow(() ->
                        new RuntimeException("Refresh token not found"));

        if (storedToken.isRevoked()) {

            // Load the user that owns this token
            User user = storedToken.getUser();

            // Revoke every refresh token that belongs to this user
            revokeAllUserRefreshTokens(user);

            // Reject the request
            throw new RuntimeException("Refresh token reuse detected");
        }

        // ==========================================================
        // STEP 5: Extract the user's email from the JWT.
        // ==========================================================
        String email = jwtService.extractUsername(refreshToken);

        // ==========================================================
        // STEP 6: Load the user from the database.
        // ==========================================================
        User user = userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new RuntimeException("User not found"));

        // ==========================================================
        // STEP 7: Convert the User entity into Spring Security's
        // UserDetails implementation.
        // ==========================================================
        UserPrincipal userPrincipal = new UserPrincipal(user);

        // ==========================================================
        // STEP 8: Validate the JWT signature and expiration.
        // ==========================================================
        if (!jwtService.isTokenValid(refreshToken, userPrincipal)) {
            throw new RuntimeException("Invalid refresh token");
        }

        // ==========================================================
        // STEP 9: Generate a brand-new Access Token.
        // ==========================================================
        String newAccessToken =
                jwtService.generateToken(userPrincipal);

        // ==========================================================
        // STEP 10: Generate a brand-new Refresh Token.
        // ==========================================================
        String newRefreshToken =
                jwtService.generateRefreshToken(userPrincipal);

        // ==========================================================
        // STEP 11: Revoke the old refresh token so it can never be
        // used again.
        // ==========================================================
        storedToken.setRevoked(true);
        refreshTokenRepository.save(storedToken);

        // ==========================================================
        // STEP 12: Store the newly generated refresh token.
        // ==========================================================
        RefreshToken refreshTokenEntity = RefreshToken.builder()
                .token(newRefreshToken)
                .user(user)
                .revoked(false)
                .createdAt(Instant.now())
                .expiresAt(
                        Instant.now().plusMillis(
                                jwtService.getRefreshTokenExpiration()
                        )
                )
                .build();

        refreshTokenRepository.save(refreshTokenEntity);

        // ==========================================================
        // STEP 13: Return the newly generated Access Token and
        // Refresh Token to the client.
        // ==========================================================
        return AuthenticationResponse.builder()
                .accessToken(newAccessToken)
                .refreshToken(newRefreshToken)
                .userId(user.getId())
                .email(user.getEmail())
                .role(user.getRole().name())
                .message("Access token refreshed successfully")
                .build();
    }




    @Override
    public void logout(LogoutRequest request) {

        RefreshToken refreshToken = refreshTokenRepository
                .findByToken(request.getRefreshToken())
                .orElseThrow(() ->
                        new RuntimeException("Refresh token not found"));

        refreshToken.setRevoked(true);

        refreshTokenRepository.save(refreshToken);
    }

    /**
     * Revokes every refresh token that belongs to the given user.
     *
     * This method is reused by:
     * - Refresh Token Reuse Detection
     * - Logout From All Devices
     * - Password Change
     * - Password Reset
     * - Account Lock
     * - Suspicious Login
     */
    private void revokeAllUserRefreshTokens(User user) {

        // ===============================================
        // STEP 1:
        // Load every refresh token that belongs to
        // this user.
        // ===============================================
        List<RefreshToken> refreshTokens =
                refreshTokenRepository.findAllByUser(user);

        // ===============================================
        // STEP 2:
        // Revoke every active refresh token.
        // ===============================================
        for (RefreshToken token : refreshTokens) {

            if (!token.isRevoked()) {
                token.setRevoked(true);
            }
        }

        // ===============================================
        // STEP 3:
        // Save all updated refresh tokens in a single
        // database operation.
        // ===============================================
        refreshTokenRepository.saveAll(refreshTokens);
    }
}