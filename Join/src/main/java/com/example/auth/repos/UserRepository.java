package com.example.auth.repos;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.auth.Entity.UserEntity;

public interface UserRepository extends JpaRepository<UserEntity, Long>{
    boolean existsByEmail(String email);
    boolean existsByUserId(String userId);
    boolean existsByNickname(String nickname);
    Optional<UserEntity> findByEmail(String email);
    Optional<UserEntity> findByUserId(String userId);
    Optional<UserEntity> findByNickname(String nickname);
}
