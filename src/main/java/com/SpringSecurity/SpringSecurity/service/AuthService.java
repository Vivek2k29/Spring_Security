package com.SpringSecurity.SpringSecurity.service;

import com.SpringSecurity.SpringSecurity.dto.JwtResponse;
import com.SpringSecurity.SpringSecurity.dto.LoginRequest;
import com.SpringSecurity.SpringSecurity.dto.SignupRequest;
import com.SpringSecurity.SpringSecurity.entity.User;
import com.SpringSecurity.SpringSecurity.exception.InvalidCredentialsException;
import com.SpringSecurity.SpringSecurity.exception.UserAlreadyExistsException;
import com.SpringSecurity.SpringSecurity.repository.UserRepository;
import com.SpringSecurity.SpringSecurity.security.JwtService;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final UserRepository repo;
    private final PasswordEncoder encoder;
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;

    public AuthService(UserRepository repo,
                       PasswordEncoder encoder,
                       AuthenticationManager authenticationManager,
                       JwtService jwtService) {

        this.repo = repo;
        this.encoder = encoder;
        this.authenticationManager = authenticationManager;
        this.jwtService = jwtService;
    }

    // SIGNUP
    public String register(SignupRequest request) {

        if (repo.findByEmail(request.getEmail()).isPresent()) {

            throw new UserAlreadyExistsException(
                    "Email already registered"
            );
        }

        User user = new User();

        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setPassword(
                encoder.encode(request.getPassword())
        );
        user.setRole("USER");

        repo.save(user);

        return "User Registered Successfully";
    }

    // LOGIN
    public JwtResponse login(LoginRequest request) {

        try {

            authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(
                            request.getEmail(),
                            request.getPassword()
                    )
            );

        } catch (Exception e) {

            throw new InvalidCredentialsException(
                    "Invalid Email or Password"
            );
        }

        User user = repo.findByEmail(
                request.getEmail()
        ).orElseThrow();

        String accessToken =
                jwtService.generateToken(
                        user.getEmail()
                );

        // Temporary refresh token
        String refreshToken =
                "refresh_token_placeholder";

        return new JwtResponse(
                accessToken,
                refreshToken
        );
    }
}