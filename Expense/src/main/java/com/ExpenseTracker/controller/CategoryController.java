package com.ExpenseTracker.controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ExpenseTracker.bean.CategoryRequest;
import com.ExpenseTracker.entity.Category;
import com.ExpenseTracker.service.CategoryService;

@RestController
@RequestMapping("/api")
public class CategoryController {

	@Autowired
	CategoryService service;
	
	@PostMapping("/createCategory")
	ResponseEntity<Category> createCategory(@RequestBody CategoryRequest request,Authentication  authentication){
		
		String email = authentication.getName();
		
		return service.createCategory(request, email);
		
	}
	
	@PutMapping("/updateCategory/{id}")
	ResponseEntity<Category> updateCategory(@PathVariable Long id,@RequestBody CategoryRequest request){
		return service.updateCategory(id,request);
	}
	
	@DeleteMapping("/deleteCategory/{id}")
	ResponseEntity<String> deleteCategory(@PathVariable Long id){
		return service.deleteCategory(id);
	}
	
	@GetMapping("/getAllCategory")
	ResponseEntity<?> getAllCategory(Authentication authentication){
		 System.out.println("🔥 AUTH USER = " + authentication.getName());
		return service.getAllCategory(authentication);
	}
	
	
}
