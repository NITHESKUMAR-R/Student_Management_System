package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.formEntity;
import com.example.demo.entity.loginEntity;
import com.example.demo.repo.formRepo;

@Service
public class formService {
	
	@Autowired
	formRepo repo;


	public String data(formEntity s) {
		 repo.save(s);
		 return "Sucessfully added..!!";
	}
	
	public List<formEntity> getdata(){
		return repo.findAll();
	}
	
	
	public List<formEntity> fetch(Integer id,String name){
		return repo.findByIdAndName(id, name);
	}
	
	
	public boolean login1(formEntity form) {

        formEntity user = repo.findByEmailAndPhoneNo(
                form.getEmail(),
                form.getPhoneNo()) ;

        if (user != null) {
            return true;
        }

        return false;
    }

	
}
