package com.RestApi.api.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

import org.springframework.web.bind.annotation.RestController;


import com.RestApi.api.Model.*;
import com.RestApi.api.Service.*;

@RestController
public class maincontroller {

	@Autowired
	StudentService studentservice;

// gettimg all the students 

	@GetMapping("/getstudents")
	public List<Student> getallstudents() {

		return studentservice.getstudents();

	}

	
@GetMapping("/studentbyid/{id}")
public Student getstudentbyid(@PathVariable int id) {
	
	return studentservice.getstudentbyid(id);
	
}

	

@PutMapping("/update/{id}")
public Student updatestudent(@PathVariable int id , @RequestBody Student updatedstudent) {
	
	 
	return studentservice.updateStudent(id, updatedstudent);
	
}


@DeleteMapping("/delete/{id}")
public String deletestudent( @PathVariable int id) {
	
	return studentservice.deletestudent(id);
	
}


@PostMapping("/addstudent")
public Student addedstudent(@RequestBody Student addstudent) {
	
	return studentservice.adstudent(addstudent);
	
	
}





}
