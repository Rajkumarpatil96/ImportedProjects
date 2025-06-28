package com.example.service.iface;

import java.util.List;

import com.example.model.User;

public interface Useriface {
User createUser(User user);
User getuserById(int id);
User updateUser(User user);
void deleteuser(int id);
List<User>getAlluser();
}
