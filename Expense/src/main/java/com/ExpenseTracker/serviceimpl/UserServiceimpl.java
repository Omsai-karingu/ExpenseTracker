package com.ExpenseTracker.serviceimpl;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.ExpenseTracker.bean.JwtResponse;
import com.ExpenseTracker.bean.LoginRequest;
import com.ExpenseTracker.bean.RegisterRequest;
import com.ExpenseTracker.entity.User;
import com.ExpenseTracker.repo.UserRepo;
import com.ExpenseTracker.security.JwtUtil;
import com.ExpenseTracker.service.CategoryService;
import com.ExpenseTracker.service.UserService;

@Service
public class UserServiceimpl implements UserService {

	@Autowired
	UserRepo repo;

	@Autowired
	PasswordEncoder passwordencoder;

	@Autowired
	AuthenticationManager authenticationManager;
	
	@Autowired
	CategoryService service;

	@Autowired
	JwtUtil jwtUtil;

	@Override
	public ResponseEntity<JwtResponse> register(RegisterRequest request) {

		if (repo.findByEmail(request.getEmail()).isPresent()) {
			return ResponseEntity.badRequest().body(new JwtResponse("Failed", 400, "Email Already Exists"));
		}

		User user = new User();

		user.setName(request.getName());
		user.setEmail(request.getEmail());
		user.setPassword(passwordencoder.encode(request.getPassword()));

		User savedUser =repo.save(user);
		
		service.seedCategories(savedUser);

		return ResponseEntity.status(201).body(new JwtResponse("Success", 201, "Registered Successfully"));
	}

	@Override
	public ResponseEntity<JwtResponse> login(LoginRequest request) {

		User user = repo.findByEmail(request.getEmail()).orElse(null);

		if (user == null) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND)
					.body(new JwtResponse(null, null, null, "User Not Found"));
		}

		try {
			Authentication authentication = authenticationManager
					.authenticate(new UsernamePasswordAuthenticationToken(request.getEmail(), request.getPassword()));

			if (authentication.isAuthenticated()) {

				String token = jwtUtil.generateToken(request.getEmail());

				return ResponseEntity.ok(new JwtResponse(token, user.getEmail(), user.getName(), "Login Successful"));
			}

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
					.body(new JwtResponse(null, null, null, "Invalid Credentials"));
		}

		return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
				.body(new JwtResponse(null, null, null, "Authentication Failed"));
	}
}
