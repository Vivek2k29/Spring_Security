package com.SpringSecurity.SpringSecurity.controller;

import com.SpringSecurity.SpringSecurity.dto.JwtResponse;
import com.SpringSecurity.SpringSecurity.dto.RefreshTokenRequest;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/admin")
public class AdminController {

    @GetMapping("/dashboard")
    public String dashboard() {

        return "Welcome Admin";
    }

    @PostMapping("/refresh")
    public JwtResponse refreshToken(
            @RequestBody
            RefreshTokenRequest request) {

        // validate refresh token

        // generate new access token

        // return response
    }
}

