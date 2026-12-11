package com.example.demo.repo;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.entity.loginEntity;

public interface loginRepo extends JpaRepository<loginEntity, Integer> {
    Optional<loginEntity> findByPhoneNo(String phoneNo);
    boolean existsByPhoneNo(String phoneNo);
    Optional<loginEntity> findByPhoneNoAndRole(String phoneNo, String role);
    Optional<loginEntity> findByPhoneNoAndRoleAndRegisteredFalse(String phoneNo, String role);
}
