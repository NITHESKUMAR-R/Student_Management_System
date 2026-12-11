package com.example.demo.dto;

public record StudentAccountResponse(Integer id, String studentName, String email,
                                     String phoneNumber, String role, boolean registered) { }
