package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.Student;
import com.example.demo.entity.formEntity;
import com.example.demo.repo.formRepo;
import com.example.demo.service.formService;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;


@RestController
@CrossOrigin(origins = "*")
@RequestMapping("/students")
public class formControler {
	
	@Autowired
	formService service;
	
	@PostMapping("/logindetils")
	public String updatedata(@RequestBody formEntity s) {
		return service.data(s);
	}
	
	@GetMapping("/data")
	public List<formEntity> data(){
		return service.getdata();
	}
	
	@GetMapping("/getdata/{id}/{name}")
	public List<formEntity> fetchdata(@PathVariable Integer id,@PathVariable String name){
		return service.fetch(id,name);
	}
	
	  @PostMapping("/login")
	    public ResponseEntity<String> login(@RequestBody formEntity form) {

	        boolean status = service.login1(form);

	        if (status) {
	            return ResponseEntity.ok("Login Successful");
	        } else {
	            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
	                    .body("Invalid Email or Phone Number");
	        }
	    }

}
