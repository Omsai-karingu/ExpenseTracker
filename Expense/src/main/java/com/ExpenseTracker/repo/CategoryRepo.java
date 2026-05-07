package com.ExpenseTracker.repo;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ExpenseTracker.entity.Category;
import com.ExpenseTracker.entity.User;

public interface CategoryRepo extends JpaRepository<Category, Long> {
	
	Optional<Category> findByIdAndUser(Long id, User user);
	
	List<Category> findByUser(User user);
}
