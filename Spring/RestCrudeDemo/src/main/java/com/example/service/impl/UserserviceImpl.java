package com.example.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.Repository.userRepository;
import com.example.model.User;
import com.example.service.iface.Useriface;
@Service
public class UserserviceImpl implements Useriface {
	@Autowired
	userRepository userRepository;

	public User createUser(User user) {
		user.setId(getMaxId());
		System.out.println(getMaxId());
		userRepository.save(user);
		return user;
	}

	public User getuserById(int id) {
		return userRepository.findById(id).get();

	}

	public User updateUser(User user) {
		userRepository.save(user);
		return user;
	}

	public void deleteuser(int id) {
		userRepository.deleteById(id);
		System.out.println("User deleted Successfully" + id);

	}

	public int getMaxId() {
		System.out.println(userRepository.findAll().size());
		return userRepository.findAll().size() + 1;
		
	}


		public List<User> getAlluser() {
			// TODO Auto-generated method stub
			return userRepository.findAll();
		}
}
