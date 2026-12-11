package com.example.demo.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.entity.formEntity;

public interface formRepo extends JpaRepository<formEntity,Integer>{
	
 List<formEntity> findByIdAndName(Integer id,String name);
 
 
 formEntity findByEmailAndPhoneNo(String email, Long phoneNo);

}
