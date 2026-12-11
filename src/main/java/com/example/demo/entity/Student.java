package com.example.demo.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="Student_Table")
public class Student {
 
	@Id
	private Integer id;
	private String stu_name;
	private String dep;
	private Long phonenumber;
	private String email;
	
	public Student(int id,String name, String dep, Long phonenumber, String email) {
		super();
		this.id=id;
		this.stu_name = name;
		this.dep = dep;
		this.phonenumber = phonenumber;
		this.email = email;
		
		
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getName() {
		return stu_name;
	}

	public void setName(String name) {
		this.stu_name = name;
	}

	public String getDep() {
		return dep;
	}

	public void setDep(String dep) {
		this.dep = dep;
	}

	public Long getPhonenumber() {
		return phonenumber;
	}

	public void setPhonenumber(Long phonenumber) {
		this.phonenumber = phonenumber;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public Student() {
		super();
	}
}
