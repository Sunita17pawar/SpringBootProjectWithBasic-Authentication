package com.RESTAPI.USER.service;

import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

import com.RESTAPI.USER.Entity.User;

public interface UserService {

	public User createUser(User user);
	public List<User> getAllUsers();
	public Optional<User> getUserById(int id);
	public User updateUserDetails(int id, User user);
	//public void deleteUser(int id);
	public boolean deleteUser(int id );
	//User updateUserFields(int id, Map<String, Object> updates);
	//public User updateUserFeilds(int id, Map<String, Object> fields);
	User updateUserFields(int id, Map<String, Object> fields);

	
	
}
