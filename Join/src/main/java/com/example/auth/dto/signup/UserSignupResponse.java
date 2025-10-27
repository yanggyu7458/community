package com.example.auth.dto.signup;

public class UserSignupResponse {
    private String username;
    private Long userId;
    private String email;
    private String nickname;

    public UserSignupResponse(Long useId, String username, String email, String nickname) {
        this.username = username;
        this.userId = useId;
        this.email = email;
        this.nickname = nickname;
    }

    // getter
    public String getUsername() {
        return username;
    }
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
