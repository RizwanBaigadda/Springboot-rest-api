package com.RestApi.api.Service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.RestApi.api.Model.*;

@Service
public class StudentService {
	
	List<Student> student = new ArrayList<>();
	
	 
	StudentService(){
		
	student.add(new Student(1, 20, "Rizwan"));
	student.add(new Student(2, 20, "mukesh"));
	student.add(new Student(3, 20, "haji"));
	student.add(new Student(4, 20, "hussain"));
	
	}
	
	
	public Student adstudent(Student newstudent) {
		
		student.add(newstudent);
		return newstudent;
	}
	
	
	public List<Student> getstudents(){
		
		return student;
	}
	
	
	// getting student by id 
	  public Student getstudentbyid(int id) {
		  
		  for (Student s : student) {
			  
		      if (s.getId() == id) {
		    	  return s;
		      }
		      
		  }
	  
		  return null;
	  
	  
	  }
	  
	  
	  
	  public Student updateStudent(int id, Student updatedStudent) {

		    for (Student s : student) {
		        if (s.getId() == id) {
		            s.setName(updatedStudent.getName());
		            s.setAge(updatedStudent.getAge());
		            return s;
		        }
		    }

		    return null;
		}
	  
	  
	  public String deletestudent(int id) {
		  
		for (Student s : student) {
			
			if (s.getId()== id) {
				
				student.remove(s);
				
				return "Studnet deleted "; 
			}
		}
		return "no student with that id ";
		
		  
	  }
	  
	  
	  
	 

}
