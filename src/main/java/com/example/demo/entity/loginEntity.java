package com.example.demo.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

/**
 * Shared authentication account for both TEACHER and STUDENT.
 * A teacher creates a student's record before the student can register.
 */
@Entity
@Table(name = "LoginDetiles")
public class loginEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false, length = 100)
    private String studentName;

    @Column(length = 150)
    private String email;

    // String is intentional: phone numbers are identifiers, not quantities.
    // It preserves leading zeroes and optional country prefixes.
    @Column(nullable = false, unique = true, length = 20)
    private String phoneNo;

    // Null until the pre-created student account completes registration.
    @Column(length = 100)
    private String password;

    // Allowed values in this project: ROLE_TEACHER and ROLE_STUDENT.
    @Column(nullable = false, length = 30)
    private String role = "ROLE_STUDENT";

    // Teacher-created student rows start false; becomes true after registration.
    @Column(nullable = false)
    private boolean registered = false;

    public loginEntity() {
    }

    public loginEntity(Integer id, String studentName, String email,
                       String phoneNo, String password, String role, boolean registered) {
        this.id = id;
        this.studentName = studentName;
        this.email = email;
        this.phoneNo = phoneNo;
        this.password = password;
        this.role = role;
        this.registered = registered;
    }

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public String getStudentName() { return studentName; }
    public void setStudentName(String studentName) { this.studentName = studentName; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPhoneNo() { return phoneNo; }
    public void setPhoneNo(String phoneNo) { this.phoneNo = phoneNo; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }

    public boolean isRegistered() { return registered; }
    public void setRegistered(boolean registered) { this.registered = registered; }
}
