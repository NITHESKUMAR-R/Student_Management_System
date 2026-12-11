package com.example.demo.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import com.example.demo.JwtUtil;
import com.example.demo.dto.AuthResponse;
import com.example.demo.dto.LoginRequest;
import com.example.demo.dto.StudentRegistrationRequest;
import com.example.demo.service.AccountService;

@RestController
@RequestMapping("/auth")
public class AuthController {
    private final AuthenticationManager authenticationManager;
    private final JwtUtil jwtUtil;
    private final AccountService accountService;

    public AuthController(AuthenticationManager authenticationManager, JwtUtil jwtUtil,
                          AccountService accountService) {
        this.authenticationManager = authenticationManager;
        this.jwtUtil = jwtUtil;
        this.accountService = accountService;
    }

    @PostMapping("/login")
    public AuthResponse login(@RequestBody LoginRequest request) {
        if (request.getPhoneNumber() == null || request.getPassword() == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Phone number and password are required");
        }
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.getPhoneNumber().trim(), request.getPassword()));
        UserDetails user = (UserDetails) authentication.getPrincipal();
        String role = user.getAuthorities().stream().findFirst().orElseThrow().getAuthority();
        return new AuthResponse(jwtUtil.generateToken(user), "Bearer", user.getUsername(), role);
    }

    @PostMapping("/student-register")
    public ResponseEntity<?> registerStudent(@RequestBody StudentRegistrationRequest request) {
        accountService.registerStudent(request);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(java.util.Map.of("message", "Student registration completed. You can now log in."));
    }
}
