package com.example.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.example.model.User;
import com.example.service.iface.Useriface;

import jakarta.validation.Valid;

@RestController
public class UserController {
	@Autowired
	Useriface useriface;

	@RequestMapping(value="/adduser",method = RequestMethod.POST)
	public User Adduser(@Valid @RequestBody User user) {
		return useriface.createUser(user);

	}

	@GetMapping("/getalluser")
	public List<User> getalluser() {
		return useriface.getAlluser();

	}

	@GetMapping("/api/get/getuser/{id}")
	public User getuserByid(@PathVariable(value = "id") int id) {
		return useriface.getuserById(id);

	}

	@PutMapping("/api/put/updateuser/{id}")
	public User UpdateuserByid( @ Valid @PathVariable(value = "id") int id, @RequestBody User user) {
		User existuser = useriface.getuserById(id);
		existuser.setName(user.getName());
		existuser.setPassword(user.getPassword());
		existuser.setEmail(user.getEmail());
		User updated_user = useriface.updateUser(existuser);
		return updated_user;

	}

	@DeleteMapping("/api/deleteuser/{id}")
	public String deleteuserByid(@PathVariable(value = "id") int id) {
		useriface.deleteuser(id);
		return "User deleted Successfully";

	}
}
