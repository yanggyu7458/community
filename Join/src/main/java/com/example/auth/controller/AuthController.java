package com.example.auth.controller;

import java.io.IOException;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.auth.dto.signup.UserSignupRequest;
import com.example.auth.dto.signup.UserSignupResponse;
import com.example.auth.service.UserService;

import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    
    private final UserService userService;
    public AuthController(UserService userService) { this.userService = userService ;}

    @PostMapping("/signup")
    public ResponseEntity<UserSignupResponse> signup(@RequestBody @Valid UserSignupRequest req) {
        UserSignupResponse res = userService.register(req);
        return ResponseEntity.ok(res);
    }

    @GetMapping("/verify")
    public ResponseEntity<Void> verifyEmail(
        @RequestParam("token") String token,
        HttpServletResponse response)
     throws IOException {
        try {
            userService.verifyEmail(token);
            response.sendRedirect("http://localhost:3000/verify-success?token=" + token);
        } catch (IllegalArgumentException e) {
            response.sendRedirect("http://localhost:3000/verify-failed?reason=" + e.getMessage());
        }

        return ResponseEntity.ok().build();
    }
}
