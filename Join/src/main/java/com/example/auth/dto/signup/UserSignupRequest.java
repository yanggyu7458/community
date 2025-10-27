package com.example.auth.dto.signup;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class UserSignupRequest {

    @NotBlank @Size(min = 4, max = 20)
    private String userId;        // 로그인 ID
    
    @Email @NotBlank
    private String email;           // 인증용 이메일

    @NotBlank @Size(min = 8, max = 64)
    private String password;

    @NotBlank @Size(min = 2, max = 20)
    private String nickname;

    // getter
    public String getUserId() {
        return userId;
    }
    public String getEmail() {
        return email;
    }
    public String getPassword() {
        return password;
    }
    public String getNickname() {
        return nickname;
    }

    // setter
    public void setUserId(String useId) {
        this.userId = useId;
    }
    public void setEmail(String email) {
        this.email = email;
    }
    public void setPassword(String password) {
        this.password = password;
    }
    public void setNickname(String nickname) {
        this.nickname = nickname;
    }
}
