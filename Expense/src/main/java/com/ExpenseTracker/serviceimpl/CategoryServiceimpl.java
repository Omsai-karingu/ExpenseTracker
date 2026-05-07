package com.ExpenseTracker.serviceimpl;

import java.net.Authenticator.RequestorType;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import com.ExpenseTracker.bean.CategoryRequest;

import com.ExpenseTracker.entity.Category;
import com.ExpenseTracker.entity.CategoryType;
import com.ExpenseTracker.entity.User;
import com.ExpenseTracker.repo.CategoryRepo;
import com.ExpenseTracker.repo.UserRepo;
import com.ExpenseTracker.service.CategoryService;

@Service
public class CategoryServiceimpl implements CategoryService {

	@Autowired
	private CategoryRepo repo;

	@Autowired
	private UserRepo userRepo;

	@Override
	public ResponseEntity<Category> createCategory(CategoryRequest request, String email) {

		User user = userRepo.findByEmail(email).orElseThrow(() -> new RuntimeException("User Not Found"));

		Category cat = new Category();
		cat.setName(request.getName());
		cat.setColor(request.getColor());
		cat.setIcon(request.getIcon());
		cat.setType(request.getType());
		cat.setUser(user);
		Category saved = repo.save(cat);

		return ResponseEntity.status(HttpStatus.CREATED).body(saved);
	}

	@Override
	public ResponseEntity<?> getAllCategory(Authentication authentication) {

		String email = SecurityContextHolder.getContext().getAuthentication().getName();

		User user = userRepo.findByEmail(email)
	            .orElseThrow(() -> new RuntimeException("User not found"));
		
		List<Category> list = repo.findByUser(user);
		 if (list.isEmpty()) {
		        seedCategories(user);
		        list = repo.findByUser(user);
		    }
		return ResponseEntity.ok(list);
	}

	@Override
	public ResponseEntity<Category> updateCategory(Long id, CategoryRequest request) {

		Category category = repo.findById(id).orElseThrow(() -> new RuntimeException("not Found"));

		category.setName(request.getName());
		category.setColor(request.getColor());
		category.setIcon(request.getIcon());
		category.setType(request.getType());

		Category updated = repo.save(category);

		return ResponseEntity.ok(updated);
	}

	@Override
	public ResponseEntity<String> deleteCategory(Long id) {
		
		Category category = repo.findById(id).orElseThrow(()-> new RuntimeException("Category not found:"));
		
		  repo.deleteById(id);
		
		return ResponseEntity.ok("Category Deleted Successfully");

	}
	
	
	public void seedCategories(User user) {

	    List<Category> list = new ArrayList<>();

	    Category c1 = new Category();
	    c1.setUser(user);
	    c1.setName("Food & Drinks");
	    c1.setType(CategoryType.ESSENTIAL);
	    list.add(c1);

	    Category c2 = new Category();
	    c2.setUser(user);
	    c2.setName("Shopping");
	    c2.setType(CategoryType.DISCRETIONARY);
	    list.add(c2);

	    Category c3 = new Category();
	    c3.setUser(user);
	    c3.setName("Transportation");
	    c3.setType(CategoryType.ESSENTIAL);
	    list.add(c3);

	    Category c4 = new Category();
	    c4.setUser(user);
	    c4.setName("Entertainment");
	    c4.setType(CategoryType.DISCRETIONARY);
	    list.add(c4);

	    Category c5 = new Category();
	    c5.setUser(user);
	    c5.setName("Bills & Utilities");
	    c5.setType(CategoryType.ESSENTIAL);
	    list.add(c5);

	    Category c6 = new Category();
	    c6.setUser(user);
	    c6.setName("Health");
	    c6.setType(CategoryType.ESSENTIAL);
	    list.add(c6);

	    Category c7 = new Category();
	    c7.setUser(user);
	    c7.setName("Travel");
	    c7.setType(CategoryType.DISCRETIONARY);
	    list.add(c7);

	    Category c8 = new Category();
	    c8.setUser(user);
	    c8.setName("Other");
	    c8.setType(CategoryType.DISCRETIONARY);
	    list.add(c8);

	    repo.saveAll(list);
	}
}
