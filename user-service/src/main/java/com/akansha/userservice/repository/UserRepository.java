package com.akansha.userservice.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.akansha.userservice.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {
	
	 Optional<User> findByEmail(String email);
	
	
}
