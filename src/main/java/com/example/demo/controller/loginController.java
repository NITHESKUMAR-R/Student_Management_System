package com.example.demo.controller;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/admin123")
public class loginController {
    @PostMapping("/logindetils")
    public void legacyRegistrationDisabled() {
        throw new ResponseStatusException(HttpStatus.GONE,
                "Public account creation is disabled. Teachers must create student records through /teacher/students.");
    }
}
