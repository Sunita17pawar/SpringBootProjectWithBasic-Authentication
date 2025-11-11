package com.RESTAPI.USER.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.RESTAPI.USER.Entity.User;
import com.RESTAPI.USER.Entity.UserPrinciples;
import com.RESTAPI.USER.Repository.UserRepository;
@Service
public class MyUserDetailsService implements UserDetailsService {

	@Autowired
	private UserRepository userRepository;
	
	
	@Override
	public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
		
		User user=userRepository.findByEmail(email);
		if(user ==null) {
			System.out.println(" user not found");
			throw new UsernameNotFoundException("user not found");
		}
		return new UserPrinciples(user);
	}

}
