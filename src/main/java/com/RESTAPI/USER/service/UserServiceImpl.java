package com.RESTAPI.USER.service;


import org.springframework.util.ReflectionUtils;

import java.lang.reflect.Field;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;


import com.RESTAPI.USER.Entity.User;
import com.RESTAPI.USER.Repository.UserRepository;

@Service
public  class UserServiceImpl  implements UserService{

	@Autowired
	private UserRepository userRepository;
	
	
	private BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
	
	@Override
	public User createUser(User user) {
		user.setPassword(encoder.encode(user.getPassword()));
		return userRepository.save(user);
	}

	@Override
	public List<User> getAllUsers() {
		
		return userRepository.findAll();
	}

	@Override
	public Optional<User> getUserById(int id) {
		
		return userRepository.findById(id);
	}

	@Override
	public User updateUserDetails(int id, User user) {
		 User userData = userRepository.findById(id).orElse(null);
		 if(userData !=null) {
			 return userRepository.save(user);
		 }
		 else {
			  throw new RuntimeException("user not found with id :"+ id);
		 }
	}

	@Override
	public boolean deleteUser(int id) {
		if(userRepository.existsById(id)) {
			userRepository.deleteById(id);
			return true;
		}
		else {
			return false;
		}
	}

	
	
	
	
	@Override
    public User updateUserFields(int id, Map<String, Object> fields) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));

        fields.forEach((key, value) -> {
        	 Field field = ReflectionUtils.findField(User.class, key);
        	 if (field != null) {
                field.setAccessible(true);
                ReflectionUtils.setField(field, user, value);
            }
        });

        return userRepository.save(user);
    }

	
	}

	
	

	
	



