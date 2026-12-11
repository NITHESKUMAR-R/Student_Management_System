package com.example.demo.controller;

import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dto.StudentAccountResponse;
import com.example.demo.service.AccountService;

@RestController
@RequestMapping("/student")
public class StudentController {
    private final AccountService accountService;
    public StudentController(AccountService accountService) { this.accountService = accountService; }

    @GetMapping("/me")
    public StudentAccountResponse myProfile(Authentication authentication) {
        return accountService.getOwnProfile(authentication.getName());
    }
}
