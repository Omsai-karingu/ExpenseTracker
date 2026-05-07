package com.ExpenseTracker.repo;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ExpenseTracker.entity.User;

public interface UserRepo extends JpaRepository<User, Long> {
	
	Optional<User> findByEmail(String email);
	
}
