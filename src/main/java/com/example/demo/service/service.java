package com.example.demo.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.Student;
import com.example.demo.repo.studentRepo;

@Service
public class service {
	
	@Autowired
	studentRepo stdrepo;
	
	//get Student By ID
	public Optional<Student> getdata(int id) {
		return stdrepo.findById(id);
	}
	
	
	//get
        public List<Student> alldata() {
        	
        	return stdrepo.findAll();
        }
        
      
        //post
        public String studentcre(Student s) {
                  stdrepo.save(s);
     	return "Scessfully Added....!!" +s.getName();
        }
        
        
        //put
        public String studentupdate(int id,Student s) {
        	 Student  data =  stdrepo.findById(id).orElse(null);
        	 if(data!=null) {
        		 data.setName(s.getName());
            	 data.setDep(s.getDep());
            	 data.setEmail(s.getEmail());
            	 data.setPhonenumber(s.getPhonenumber());
            	 stdrepo.save(data);
            	return "Updated sucessfully....!!!";
        	 }
        	 return "Student Not Found..";
        	 
        }


        //pathch
        public String dataUpdate(Student s,int id) {
        	   Student data= stdrepo.findById(id).orElse(null);
        	   
        	   if(data==null) {
        		   return "Student Not Found...";
        	   }
        	   if(s.getName()!=null) {
        		   data.setName(s.getName());
        	   }
        	   if(s.getDep()!=null) {
        		   data.setDep(s.getDep());
        	   }
        	   if(s.getEmail()!=null) {
        		   data.setEmail(s.getEmail());
        	   }
        	   if (s.getPhonenumber() != null) {
        	        data.setPhonenumber(s.getPhonenumber());
        	    }
        	   stdrepo.save(data);
        	return "Student Updated Successfully";
        }
        
        //delete
        public String deldate(int id) {
        	stdrepo.deleteById(id);
        	return "Deleted....";
        }
}

