package com.tap.dao;

import java.util.List;

import com.tap.models.User;

public interface UserDAO {

	public int addUser(User user);
	
	public User getUser(int userId);

	public User getUserByName(String username);
	
	public List<User> getAllUsers();
	
	public void updateUser(User user);
	
	public void deleteUser(int UserId);
	
	
}
