package com.tutorialsservice.demo.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.tutorialsservice.demo.beans.Tutorials;
import com.tutorialsservice.demo.controllers.AddResponse;
import com.tutorialsservice.demo.repositories.TutorialsRepository;

@Component
public class TutorialsServices {
	
	@Autowired
TutorialsRepository tutorialrepo;
	
	public List<Tutorials> getAllTutorials(){
		
		return tutorialrepo.findAll();
		
	}
	
	public Tutorials getTutorialsById(int Id) {
		return tutorialrepo.findById(Id).get();
		
	}
	
	public Tutorials getTutorialsByTitle(String Title) {
		List<Tutorials> tutorials=tutorialrepo.findAll();
	
		Tutorials tutorial=null;
		
		for (Tutorials tutor : tutorials) {
			if(tutor.getTitle().equalsIgnoreCase(Title))
				tutorial=tutor;
		}
		
		return tutorial;
	}
	public Tutorials addTutorials(Tutorials Tutorial)
	{
		Tutorial.setId(getMaxId());
		tutorialrepo.save(Tutorial);
		return Tutorial;
	}
	
	
	public int getMaxId() {
		return tutorialrepo.findAll().size()+1;

	}
	public Tutorials updateTutorial(Tutorials tutorials) {
		
		tutorialrepo.save(tutorials);
		return tutorials;
	
		
	}
	public AddResponse deleteTutorials(int id) {
		
		
		tutorialrepo.deleteById(id);
		AddResponse res = new AddResponse();
		res.setMsg("Deleted...");
		res.setId(id);

		return res;
	}
	
	
	

}
