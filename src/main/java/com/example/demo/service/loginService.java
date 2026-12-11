package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.demo.entity.loginEntity;
import com.example.demo.repo.loginRepo;

@Service
public class loginService {

    @Autowired
     loginRepo repo;

    @Autowired
    BCryptPasswordEncoder encoder;

    // Register
    public String data(loginEntity s) {

        // Password hash
        s.setPassword(encoder.encode(s.getPassword()));

        repo.save(s);

        return "Successfully Added";
    }

    // Get All Users
    public List<loginEntity> getdata() {
        return repo.findAll();
    }


}