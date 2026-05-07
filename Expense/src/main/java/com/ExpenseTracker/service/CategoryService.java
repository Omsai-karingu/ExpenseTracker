package com.ExpenseTracker.service;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;

import com.ExpenseTracker.bean.CategoryRequest;
import com.ExpenseTracker.entity.Category;
import com.ExpenseTracker.entity.User;

public interface CategoryService {

	ResponseEntity<Category> createCategory(CategoryRequest request,String email);

	ResponseEntity<?> getAllCategory(Authentication authentication);

	ResponseEntity<Category> updateCategory(Long id, CategoryRequest request);

	ResponseEntity<String> deleteCategory(Long id);

	void seedCategories(User user);
}
