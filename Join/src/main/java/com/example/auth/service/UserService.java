package com.example.auth.service;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.auth.Entity.UserEntity;
import com.example.auth.dto.signup.UserSignupRequest;
import com.example.auth.dto.signup.UserSignupResponse;
import com.example.auth.repos.UserRepository;

@Service
public class UserService {
    
    private final UserRepository userRepository;
    
    private final PasswordEncoder passwordEncoder; // BCrypt

    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Transactional
    public UserSignupResponse register(UserSignupRequest req) {
        // 이메일 중복 체크
        if (userRepository.existexistsByEmail(req.getEmail())) {
            throw new IllegalArgumentException("이미 존재하는 이메일 입니다.");
        }

        // 비밀번호 해시
        String hash = passwordEncoder.encode(req.getPassword());

        // 저장
        UserEntity saved = userRepository.save(new UserEntity(req.getEmail(), hash, req.getNickname()));

        return new UserSignupResponse(saved.getId(), saved.getEmail(), saved.getNickname());
    }
}
