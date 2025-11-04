package com.example.auth.service;

import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.auth.Entity.EmailVerificationToken;
import com.example.auth.Entity.UserEntity;
import com.example.auth.dto.signup.UserSignupRequest;
import com.example.auth.dto.signup.UserSignupResponse;
import com.example.auth.repos.EmailVerificationTokenRepository;
import com.example.auth.repos.UserRepository;

@Service
public class UserService {
    
    private final UserRepository userRepository;
    private final EmailVerificationTokenRepository tokenRepository;
    private final PasswordEncoder passwordEncoder; // BCrypt
    private final JavaMailSender mailSender;

    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder, EmailVerificationTokenRepository tokenRepository, JavaMailSender mailSender) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.tokenRepository = tokenRepository;
        this.mailSender = mailSender;
    }

    @Transactional
    public UserSignupResponse register(UserSignupRequest req) {
        // 이메일 중복 체크
        if (userRepository.existsByEmail(req.getEmail())) {
            throw new IllegalArgumentException("이미 존재하는 이메일입니다.");
        }
        // 아이디 중복 체크
        if (userRepository.existsByUserId(req.getUserId())) {
            throw new IllegalArgumentException("이미 존재하는 아이디입니다.");
        }
        // 닉네임 중복 체크
        if (userRepository.existsByNickname(req.getNickname())) {
            throw new IllegalArgumentException("이미 존재하는 닉네임입니다.");
        }

        // 비밀번호 암호화 후 저장
        String hash = passwordEncoder.encode(req.getPassword());
        UserEntity user = new UserEntity(req.getUserId(), req.getEmail(), hash, req.getNickname());
        userRepository.save(user);

        // 인증 토큰 생성 및 저장
        EmailVerificationToken token = new EmailVerificationToken(user);
        tokenRepository.save(token);

        // 인증 이메일 발송
        sendVerificationEmail(user.getEmail(), token.getToken());

        return new UserSignupResponse(
                user.getId(),
                user.getUserId(),
                user.getEmail(),
                user.getNickname()
        );
    }

    // 인증 메일 전송 로직
    private void sendVerificationEmail(String email, String token) {
        String verifyLink = "http://localhost:8080/api/auth/verfiy?token=" + token;

        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(email);
        message.setSubject("[회원가입 이메일 인증]");
        message.setText("안녕하세요. 아래 링크를 클릭하여 이메일 인증을 완료하세요:\n\n" + verifyLink +  "\n\n이 링크는 30분 동안만 유효합니다.");
    
        mailSender.send(message);
    }

    // 이메일 인증 검증 로직
    public void verifyEmail(String token) {
        EmailVerificationToken verificationToken = tokenRepository.findByToken(token)
        .orElseThrow(() -> new IllegalArgumentException("잘못된 인증 링크입니다."));

        // 만료 확인
        if (verificationToken.isExpired()) {
            throw new IllegalArgumentException("인증 링크가 만료되었습니다.");
        }

        // 이미 사용된 토큰인지 확인
        if (verificationToken.isUsed()) {
            throw new IllegalArgumentException("이미 사용된 인증토큰입니다.");
        }

        // 유저 정보 가져오기
        UserEntity user = verificationToken.getUser();
        user.verifyEmail(); // emailVerified = true 로 변경

        // 토큰 사용 처리
        verificationToken.markAsUsed();
        tokenRepository.save(verificationToken);
    }
}
