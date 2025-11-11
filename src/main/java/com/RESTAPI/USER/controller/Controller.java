package com.RESTAPI.USER.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.RESTAPI.USER.Entity.User;
import com.RESTAPI.USER.Exceptionn.IDNotFoundException;
import com.RESTAPI.USER.Exceptionn.MandatoryFeildMissingException;
import com.RESTAPI.USER.service.UserService;

@RestController
public class Controller {

	@Autowired
	private UserService userService;
	
@PostMapping("/user")	
public User addUserDetail(@RequestBody User user) {
	if(user.getName().isEmpty() || user.getCity().isEmpty() || user.getEmail().isEmpty() || user.getPassword().isEmpty()) {
		throw new MandatoryFeildMissingException("something is missing!!!!");
	}
	
	return userService.createUser(user);
}

@GetMapping("/users")
public List<User> getAllUserDetails(){
	return userService.getAllUsers();
}

@GetMapping("/user/{id}")
public ResponseEntity getUserDetail(@PathVariable int id) {
	User user= userService.getUserById(id).orElse(null);
	if(user !=null) {
		return ResponseEntity.ok(user);
	}
	else {
		throw new IDNotFoundException("student id is not present in the system!!!");
	}
	
}

@PutMapping("/user/{id}")
public ResponseEntity<User> updateUserDetail(@PathVariable int id, @RequestBody User user) {
	 User updateUser=userService.updateUserDetails(id,user);
	 if(updateUser !=null) {
		 return ResponseEntity.ok(updateUser);
	 }
	 else {
		 return ResponseEntity.notFound().build();
	 }
}

@DeleteMapping("/user/{id}")
public ResponseEntity<Void> deleteUser(@PathVariable int id) {
	
    boolean deleted = userService.deleteUser(id);
    if (deleted) {
        return ResponseEntity.noContent().build();  
    } else {
        return ResponseEntity.notFound().build();   
    }
}

      

@PatchMapping("/user/{id}")
public ResponseEntity<User> patchUser(@PathVariable int id, @RequestBody Map<String, Object> fields) {
    try {
        User updatedUser = userService.updateUserFields(id, fields);
        return ResponseEntity.ok(updatedUser);
    } catch (RuntimeException e) {
        return ResponseEntity.notFound().build();
    }
}


}



