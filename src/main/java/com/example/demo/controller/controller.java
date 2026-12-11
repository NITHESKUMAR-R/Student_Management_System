package com.example.demo.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.Student;
import com.example.demo.service.service;

@RestController
public class controller {

	@Autowired
	service ser;
	
	@GetMapping("/StudentId")
	public Optional<Student> studentinfo(@RequestParam int id) {
        return ser.getdata(id);

	}
	
	
	@GetMapping("/studentalldata")
	List<Student> studentinfo() {
		return ser.alldata();
	}
	
	
	@PostMapping("/createstudent")
	public String creatrstd(@RequestBody Student s){
		return ser.studentcre(s);
	}
	
	
	@PutMapping("/updatestudent/{id}")
	public String update(@PathVariable int id,@RequestBody Student s) {
		return ser.studentupdate(id,s);
	}
	

	@PatchMapping ("/update/{id}")
	public String updatedata(@PathVariable int id,@RequestBody Student s) {
		return ser.dataUpdate(s,id);
	}
	

	@DeleteMapping("/delete/{id}")
	public String delete(@PathVariable int id) {
		return ser.deldate(id);
	}
	
}
