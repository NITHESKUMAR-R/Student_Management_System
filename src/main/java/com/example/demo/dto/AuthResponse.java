package com.example.demo.dto;

public record AuthResponse(String token, String tokenType, String phoneNumber, String role) { }
