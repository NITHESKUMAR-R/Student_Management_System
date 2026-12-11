package com.example.demo.service;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import com.example.demo.dto.CreateStudentRequest;
import com.example.demo.dto.StudentAccountResponse;
import com.example.demo.dto.StudentRegistrationRequest;
import com.example.demo.entity.loginEntity;
import com.example.demo.repo.loginRepo;

@Service
public class AccountService {
    private static final String STUDENT_ROLE = "ROLE_STUDENT";
    private final loginRepo repo;
    private final PasswordEncoder passwordEncoder;

    public AccountService(loginRepo repo, PasswordEncoder passwordEncoder) {
        this.repo = repo;
        this.passwordEncoder = passwordEncoder;
    }

    @Transactional
    public StudentAccountResponse createStudent(CreateStudentRequest request) {
        String phone = normalizePhone(request.getPhoneNumber());
        if (request.getStudentName() == null || request.getStudentName().isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Student name is required");
        }
        if (repo.existsByPhoneNo(phone)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Phone number already exists");
        }
        loginEntity account = new loginEntity();
        account.setStudentName(request.getStudentName().trim());
        account.setEmail(request.getEmail());
        account.setPhoneNo(phone);
        account.setRole(STUDENT_ROLE);
        account.setPassword(null);
        account.setRegistered(false);
        return toResponse(repo.save(account));
    }

    @Transactional(readOnly = true)
    public List<StudentAccountResponse> getStudents() {
        return repo.findAll().stream()
                .filter(account -> STUDENT_ROLE.equals(account.getRole()))
                .map(this::toResponse).toList();
    }

    @Transactional(readOnly = true)
    public StudentAccountResponse getStudent(Integer id) {
        return toResponse(findStudent(id));
    }

    @Transactional
    public StudentAccountResponse updateStudent(Integer id, CreateStudentRequest request) {
        loginEntity account = findStudent(id);
        if (request.getStudentName() != null && !request.getStudentName().isBlank()) {
            account.setStudentName(request.getStudentName().trim());
        }
        if (request.getEmail() != null) account.setEmail(request.getEmail());
        if (request.getPhoneNumber() != null && !request.getPhoneNumber().isBlank()) {
            String newPhone = normalizePhone(request.getPhoneNumber());
            repo.findByPhoneNo(newPhone).ifPresent(existing -> {
                if (!existing.getId().equals(id)) {
                    throw new ResponseStatusException(HttpStatus.CONFLICT, "Phone number already exists");
                }
            });
            account.setPhoneNo(newPhone);
        }
        return toResponse(repo.save(account));
    }

    @Transactional
    public void deleteStudent(Integer id) {
        repo.delete(findStudent(id));
    }

    @Transactional
    public void registerStudent(StudentRegistrationRequest request) {
        String phone = normalizePhone(request.getPhoneNumber());
        if (request.getPassword() == null || request.getPassword().length() < 8) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Password must contain at least 8 characters");
        }
        loginEntity account = repo.findByPhoneNoAndRoleAndRegisteredFalse(phone, STUDENT_ROLE)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.BAD_REQUEST,
                        "Phone number was not pre-registered by the teacher, or registration is already completed"));
        account.setPassword(passwordEncoder.encode(request.getPassword()));
        account.setRegistered(true);
        repo.save(account);
    }

    @Transactional(readOnly = true)
    public StudentAccountResponse getOwnProfile(String phoneNumber) {
        loginEntity account = repo.findByPhoneNoAndRole(phoneNumber, STUDENT_ROLE)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Student account not found"));
        return toResponse(account);
    }

    private loginEntity findStudent(Integer id) {
        loginEntity account = repo.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Student not found"));
        if (!STUDENT_ROLE.equals(account.getRole())) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Student not found");
        }
        return account;
    }

    private String normalizePhone(String phone) {
        if (phone == null || !phone.trim().matches("\\+?[0-9]{7,15}")) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Enter a valid phone number (7-15 digits)");
        }
        return phone.trim();
    }

    private StudentAccountResponse toResponse(loginEntity account) {
        return new StudentAccountResponse(account.getId(), account.getStudentName(), account.getEmail(),
                account.getPhoneNo(), account.getRole(), account.isRegistered());
    }
}
