package com.example.demo.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dto.CreateStudentRequest;
import com.example.demo.dto.StudentAccountResponse;
import com.example.demo.service.AccountService;

@RestController
@RequestMapping("/teacher/students")
public class TeacherStudentController {
    private final AccountService accountService;
    public TeacherStudentController(AccountService accountService) { this.accountService = accountService; }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public StudentAccountResponse create(@RequestBody CreateStudentRequest request) {
        return accountService.createStudent(request);
    }

    @GetMapping
    public List<StudentAccountResponse> all() { return accountService.getStudents(); }

    @GetMapping("/{id}")
    public StudentAccountResponse one(@PathVariable Integer id) { return accountService.getStudent(id); }

    @PutMapping("/{id}")
    public StudentAccountResponse update(@PathVariable Integer id, @RequestBody CreateStudentRequest request) {
        return accountService.updateStudent(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Integer id) { accountService.deleteStudent(id); }
}
