package com.RESTAPI.USER.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.RESTAPI.USER.Entity.User;
import java.util.List;
import java.util.Optional;


public interface UserRepository  extends JpaRepository< User, Integer>{

	  User findByEmail(String email);
}
