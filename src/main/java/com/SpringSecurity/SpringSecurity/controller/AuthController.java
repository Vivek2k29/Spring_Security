package com.SpringSecurity.SpringSecurity.controller;

import com.SpringSecurity.SpringSecurity.dto.JwtResponse;
import com.SpringSecurity.SpringSecurity.dto.LoginRequest;
import com.SpringSecurity.SpringSecurity.dto.RefreshTokenRequest;
import com.SpringSecurity.SpringSecurity.dto.SignupRequest;
import com.SpringSecurity.SpringSecurity.entity.RefreshToken;
import com.SpringSecurity.SpringSecurity.repository.RefreshTokenRepository;
import com.SpringSecurity.SpringSecurity.security.JwtService;
import com.SpringSecurity.SpringSecurity.service.AuthService;
import com.SpringSecurity.SpringSecurity.service.RefreshTokenService;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final AuthService authService;
    private final RefreshTokenService refreshTokenService;
    private final JwtService jwtService;
    private final RefreshTokenRepository refreshTokenRepository;

    public AuthController(
            AuthService authService,
            RefreshTokenService refreshTokenService,
            JwtService jwtService,
            RefreshTokenRepository refreshTokenRepository) {

        this.authService = authService;
        this.refreshTokenService = refreshTokenService;
        this.jwtService = jwtService;
        this.refreshTokenRepository = refreshTokenRepository;
    }

    // Signup
    @PostMapping("/signup")
    public String signup(
            @RequestBody SignupRequest request) {

        return authService.register(request);
    }

    // Login
    @PostMapping("/login")
    public JwtResponse login(
            @RequestBody LoginRequest request) {

        return authService.login(request);
    }

    // Refresh Token
    @PostMapping("/refresh")
    public JwtResponse refreshToken(
            @RequestBody RefreshTokenRequest request) {

        RefreshToken refreshToken =
                refreshTokenService.verifyToken(
                        request.getRefreshToken()
                );

        String accessToken =
                jwtService.generateToken(
                        refreshToken
                                .getUser()
                                .getEmail()
                );

        return new JwtResponse(
                accessToken,
                refreshToken.getToken()
        );
    }

    // Logout
    @PostMapping("/logout")
    public String logout(
            @RequestBody RefreshTokenRequest request) {

        refreshTokenRepository
                .findByToken(request.getRefreshToken())
                .ifPresent(refreshTokenRepository::delete);

        return "Logged Out Successfully";
    }
}