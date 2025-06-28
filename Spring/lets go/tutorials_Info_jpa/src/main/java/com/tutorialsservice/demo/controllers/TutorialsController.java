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
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.tutorialsservice.demo.beans.Tutorials;
import com.tutorialsservice.demo.services.TutorialsServices;

@RestController
public class TutorialsController {

	@Autowired
	TutorialsServices tutorserv;

	@GetMapping("/getTutorials")
	public List<Tutorials> getTutorials(){
		
		return tutorserv.getAllTutorials();
	}
	
	@GetMapping("/getTutorials/{id}")
	public ResponseEntity<Tutorials> getTutorialsById(@PathVariable(value="id") int id)
	{
		try {
			Tutorials Tutorial=	tutorserv.getTutorialsById(id);
		return new ResponseEntity<Tutorials>(Tutorial,HttpStatus.OK);
		}
		catch(Exception e)
		{
			return new 	ResponseEntity<>(HttpStatus.NOT_FOUND);
		}
	}
	
	@GetMapping("/getTutorials/tutorialname")
	public ResponseEntity<Tutorials> getTutorialsByTitle(@RequestParam(value="name") String TutorialsTitle)
	{
		try {
			Tutorials Tutorial=	tutorserv.getTutorialsByTitle(TutorialsTitle);
		return new ResponseEntity<Tutorials>(Tutorial,HttpStatus.OK);
		}
		catch(Exception e)
		{
			return new 	ResponseEntity<>(HttpStatus.NOT_FOUND);
		}
	}
	
	@PostMapping("/addTutorials")
	public Tutorials addTutorials(@RequestBody Tutorials Tutorials)
	{
		return 	tutorserv.addTutorials(Tutorials);
	}
	
	@PutMapping("/updateTutorials/{id}")
	public ResponseEntity<Tutorials> updateCountry(@PathVariable(value="id") int id,@RequestBody Tutorials Tutorial)
	{
		try {
			Tutorials existTutorials=	tutorserv.getTutorialsById(id);
			
			existTutorials.setTitle(Tutorial.getTitle());
			existTutorials.setDescription(Tutorial.getDescription());
			existTutorials.setPublished(Tutorial.getPublished());
			
			Tutorials updatedTutorial=	tutorserv.updateTutorial(existTutorials);
			return new ResponseEntity<Tutorials>(updatedTutorial,HttpStatus.OK);
		}
		
		catch(Exception e)
		{
			return new 	ResponseEntity<>(HttpStatus.CONFLICT);
		}
		}
		
		
	
	@DeleteMapping("/deleteTutorials/{id}")
	public AddResponse deleteTutorials(@PathVariable(value="id") int id)
	{
		return 	tutorserv.deleteTutorials(id);
	}
}
