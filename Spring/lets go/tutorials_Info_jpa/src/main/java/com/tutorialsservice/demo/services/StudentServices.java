package com.tutorialsservice.demo.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.tutorialsservice.demo.beans.Student;
import com.tutorialsservice.demo.controllers.AddResponse;
import com.tutorialsservice.demo.repositories.StudentRepository;

@Component
public class StudentServices {
	
	@Autowired
StudentRepository Studentrepo;
	
	public List<Student> getAllStudent(){
		
		return Studentrepo.findAll();
		
	}
	
	public Student getStudentById(int Id) {
		return Studentrepo.findById(Id).get();
		
	}
	

	public Student addStudent(Student student)
	{
		
		
		Studentrepo.save(student);
		return student;
	}
	
	
//	public int getMaxId() {
//		return Studentrepo.findAll().size()+1;
//
//	}
	public Student updatestudent(Student students) {
		
		Studentrepo.save(students);
		return students;
	
		
	}
	public AddResponse deleteStudent(int id) {
		
		
		Studentrepo.deleteById(id);
		AddResponse res = new AddResponse();
		res.setMsg("Deleted...");
		res.setId(id);

		return res;
	}
	
	
	

}
