package net.javaguides.springboot.controller;

import java.util.List;

import javax.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import net.javaguides.springboot.entity.Usr;
import net.javaguides.springboot.exception.ResourceNotFoundException;
import net.javaguides.springboot.repository.UsrRepository;

@RestController
@RequestMapping("/api/usr")
public class UsrController {

	@Autowired
	private UsrRepository usrRepo;

	@GetMapping
	public List<Usr> getAllUsrs() {
		return this.usrRepo.findAll();
	}

	@GetMapping("/{id}")
	public Usr getUsrById(@PathVariable (value = "id") long usrId) {
		return this.usrRepo.findById(usrId)
				.orElseThrow(() -> new ResourceNotFoundException("User not found with id :" + usrId));
	}

	@PostMapping
	public Usr createUsr(@Valid @RequestBody Usr usr) {
		return this.usrRepo.save(usr);
	}
	
	@PutMapping("/{id}")
	public Usr updateUsr(@Valid @RequestBody Usr usr, @PathVariable ("id") long usrId) {
		 Usr existingUsr = this.usrRepo.findById(usrId)
			.orElseThrow(() -> new ResourceNotFoundException("User not found with id :" + usrId));
		 existingUsr.setName(usr.getName());
		 existingUsr.setEmail(usr.getEmail());
		 existingUsr.setPassword(usr.getPassword());
		 return this.usrRepo.save(existingUsr);
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<Usr> deleteUsr(@PathVariable ("id") long usrId){
		 Usr existingUsr = this.usrRepo.findById(usrId)
					.orElseThrow(() -> new ResourceNotFoundException("User not found with id :" + usrId));
		 this.usrRepo.delete(existingUsr);
		 return ResponseEntity.ok().build();
	}
}
