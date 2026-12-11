package com.example.demo.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.entity.Student;

import jakarta.persistence.Id;

public interface studentRepo extends JpaRepository <Student, Integer>{
	
//	Student findByIdAndName(int id,String stu_name);

	

}
