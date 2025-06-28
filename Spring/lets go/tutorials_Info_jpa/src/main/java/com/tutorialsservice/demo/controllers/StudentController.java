package com.tutorialsservice.demo.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.tutorialsservice.demo.beans.Student;
import com.tutorialsservice.demo.services.StudentServices;

@RestController
public class StudentController {

	@Autowired
	StudentServices stuserv;

	@GetMapping("/getStudent")
	public List<Student> getStudent(){
		
		return stuserv.getAllStudent();
	}
	
	@GetMapping("/getStudent/{id}")
	public ResponseEntity<Student> getStudentById(@PathVariable(value="id") int id)
	{
		try {
			Student Tutorial=	stuserv.getStudentById(id);
		return new ResponseEntity<Student>(Tutorial,HttpStatus.OK);
		}
		catch(Exception e)
		{
			return new 	ResponseEntity<>(HttpStatus.NOT_FOUND);
		}
	}
	
	
	
	@PostMapping("/addStudent")
	public Student addStudent(@RequestBody Student Student )
	{
		return 	stuserv.addStudent(Student);
	}
	
	@PutMapping("/updateStudent/{id}")
	public ResponseEntity<Student> updateCountry(@PathVariable(value="id") int id,@RequestBody Student Student)
	{
		try {
			Student existStudent=	stuserv.getStudentById(id);
			
			existStudent.setDid(Student.getDid());
			existStudent.setStuname(Student.getStuname());
			existStudent.setPassnum(Student.getPassnum());
			
			Student updatedStudent=	stuserv.updatestudent(existStudent);
			return new ResponseEntity<Student>(updatedStudent,HttpStatus.OK);
		}
		
		catch(Exception e)
		{
			return new 	ResponseEntity<>(HttpStatus.CONFLICT);
		}
		}
		
		
	
	@DeleteMapping("/deleteStudent/{id}")
	public AddResponse deleteStudent(@PathVariable(value="id") int id)
	{
		return 	stuserv.deleteStudent(id);
	}
}
