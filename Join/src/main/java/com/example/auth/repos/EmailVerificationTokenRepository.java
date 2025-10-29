package com.example.auth.repos;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.auth.Entity.EmailVerificationToken;

public interface EmailVerificationTokenRepository extends JpaRepository<EmailVerificationToken, String>{
    Optional<EmailVerificationToken> findByToken(String token);
}
