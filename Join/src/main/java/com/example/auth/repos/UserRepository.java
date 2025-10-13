package com.example.auth.repos;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.auth.Entity.UserEntity;

public interface UserRepository extends JpaRepository<UserEntity, Long>{
    boolean existexistsByEmail(String email);
    Optional<UserEntity> findByEmail(String email);
}
