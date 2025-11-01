package com.smartlogix.controller;

import com.smartlogix.model.LoginRequest;
import com.smartlogix.model.SignUpRequest;
import com.smartlogix.service.AuthService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/login")
    public String login(@RequestBody LoginRequest loginRequest) {
        // Handle login logic here
        return "Login successful for user: " + loginRequest.getEmail();
    }

    @PostMapping("/signup")
    public String signup(@RequestBody SignUpRequest signUpRequest) {
        authService.signup(signUpRequest);
        return "User registered successfully";
    }
}
