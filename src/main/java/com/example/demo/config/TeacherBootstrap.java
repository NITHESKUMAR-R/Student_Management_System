package com.example.demo.config;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.example.demo.entity.loginEntity;
import com.example.demo.repo.loginRepo;

@Configuration
public class TeacherBootstrap {
    private static final Logger log = LoggerFactory.getLogger(TeacherBootstrap.class);

    @Bean
    CommandLineRunner createInitialTeacher(loginRepo repo, PasswordEncoder encoder,
            @Value("${app.teacher.phone:}") String phone,
            @Value("${app.teacher.name:}") String name,
            @Value("${app.teacher.password:}") String password) {
        return args -> {
            if (phone.isBlank() || name.isBlank() || password.isBlank()) {
                log.warn("Initial teacher not created. Set TEACHER_PHONE, TEACHER_NAME and TEACHER_PASSWORD environment variables.");
                return;
            }
            if (repo.existsByPhoneNo(phone.trim())) {
                log.info("Teacher bootstrap skipped: phone number already exists.");
                return;
            }
            if (password.length() < 8) {
                throw new IllegalStateException("TEACHER_PASSWORD must contain at least 8 characters");
            }
            loginEntity teacher = new loginEntity();
            teacher.setStudentName(name.trim());
            teacher.setPhoneNo(phone.trim());
            teacher.setPassword(encoder.encode(password));
            teacher.setRole("ROLE_TEACHER");
            teacher.setRegistered(true);
            repo.save(teacher);
            log.info("Initial teacher account created.");
        };
    }
}
