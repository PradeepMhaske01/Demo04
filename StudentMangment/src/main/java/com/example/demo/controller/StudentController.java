package com.example.demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.Student;
import com.example.demo.service.StudentService;

@RestController 
public class StudentController {
	
	@PostMapping("addstudent")
	String addStudent(@RequestBody Student s){
		
		StudentService sc = new StudentService();
		return sc.saveDataIndb(s);
	 	
	}
	@GetMapping("getstudent")
	Student getStudent(){
		
		StudentService sc = new StudentService();
		return sc.getdatafromdb();
		
		
	}
	

}
