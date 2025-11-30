package com.bitebox.dao;

import java.util.List;

import com.bitebox.model.User;

public interface UserDao {
  
	void addUser(User user);
	User getUser(int usersId);
	void deleteUser(int userId);
	void updateUser(User user);
	List<User> getAllUsers();
	User validateUser(String email,String password);
	boolean registerUser(String name, String email, String userName, String password);

}
