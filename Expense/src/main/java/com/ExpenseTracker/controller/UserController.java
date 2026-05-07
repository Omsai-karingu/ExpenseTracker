package com.ExpenseTracker.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ExpenseTracker.bean.JwtResponse;
import com.ExpenseTracker.bean.LoginRequest;
import com.ExpenseTracker.bean.RegisterRequest;
import com.ExpenseTracker.service.UserService;

@RestController
@RequestMapping("/api")
public class UserController {

	@Autowired
	UserService service;

	@PostMapping("/register")
	public ResponseEntity<JwtResponse> register(@RequestBody RegisterRequest request) {
		return service.register(request);
	}
	
	
	@PostMapping("/login")
	public ResponseEntity<JwtResponse> login(@RequestBody LoginRequest request){
		return service.login(request);
	}
	
	
	
}
