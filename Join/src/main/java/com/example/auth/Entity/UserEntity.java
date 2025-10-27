package com.example.auth.Entity;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;

@Entity
@Table(name = "Users", uniqueConstraints = {
    @UniqueConstraint(name = "uk_user_email", columnNames = "email")
})
public class UserEntity {
    
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;    //내부 PK

    @Column(nullable = false, unique = true, length=30)
    private String userId;    //실제 로그인용 아이디

    @Column(nullable = false, length = 120)
    private String email;       //인증용 이메일

    @Column(nullable = false, length = 100)
    private String passwordHash;

    @Column(nullable = false, unique = true, length = 40)
    private String nickname;

    @Column(nullable = false)
    private boolean emailVerified = false;

    @Column(nullable = false)
    private LocalDateTime createdAt = LocalDateTime.now();

    protected UserEntity() {}

    public UserEntity(String email, String passwordHash, String nickname, String userId) {
        this.userId = userId;
        this.email = email;
        this.passwordHash = passwordHash;
        this.nickname = nickname;
    }

    //getters
    public Long getId() {
        return id;
    }
    public String getUserId() {
        return userId;
    }
    public String getEmail() {
        return email;
    }
    public String getPasswordHash() {
        return passwordHash;
    }

    public String getNickname() {
        return nickname;
    }

    public boolean isEmailVerified() {
        return emailVerified;
    }

    public LocalDateTime getCrDateTime() {
        return createdAt;
    }

    public void verifyEmail() {
        this.emailVerified = true;
    }

}
