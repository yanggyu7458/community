package com.example.auth.Entity;

import java.time.LocalDateTime;
import java.util.UUID;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class EmailVerificationToken {
    
    @Id
    private String token; // UUID

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private UserEntity user;

    @Column(nullable = false)
    private LocalDateTime expiryDateTime;

    @Column(nullable = false)
    private boolean used = false;

    protected EmailVerificationToken() {}

    public EmailVerificationToken(UserEntity user) {
        this.token = UUID.randomUUID().toString();
        this.user = user;
        this.expiryDateTime = LocalDateTime.now().plusMinutes(30); // 30분 유효
    }

    public String getToken() { return token; }
    public UserEntity getUser() { return user; }
    public boolean isExpired() { return LocalDateTime.now().isAfter(expiryDateTime); }
    public boolean isUsed() { return used; }

    // setter 대신 토큰 사용 처리
    public void markAsUsed() { this.used = true; }
}
