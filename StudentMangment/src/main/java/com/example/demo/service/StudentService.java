package com.example.demo.service;

import com.example.demo.entity.Student;

public class StudentService {
	
	 public String saveDataIndb(Student s){
		System.out.println("Student is added");
		
		return " student added";
	}
	public Student getdatafromdb(){
		 
		 Student s = new Student ();
		 s.setId(25);
		 s.setAddres("pune");
		 s.setName("Prasad");
		 s.setDivi("A");
		 return s;
		 
		 
		 
	 }

}
