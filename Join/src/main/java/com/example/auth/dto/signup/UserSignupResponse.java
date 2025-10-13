package com.example.auth.dto.signup;

public class UserSignupResponse {
    private Long userId;
    private String email;
    private String nickname;

    public UserSignupResponse(Long useId, String email, String nickname) {
        this.userId = useId;
        this.email = email;
        this.nickname = nickname;
    }

    // getter
    public Long getUserId() {
        return userId;
    }
    public String getEmail() {
        return email;
    }
    public String nickname() {
        return nickname;
    }
}
