package com.example.auth.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.auth.dto.signup.UserSignupRequest;
import com.example.auth.dto.signup.UserSignupResponse;
import com.example.auth.service.UserService;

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
}
