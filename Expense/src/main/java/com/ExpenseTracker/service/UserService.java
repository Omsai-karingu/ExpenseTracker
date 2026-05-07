package com.ExpenseTracker.service;

import org.springframework.http.ResponseEntity;

import com.ExpenseTracker.bean.JwtResponse;
import com.ExpenseTracker.bean.LoginRequest;
import com.ExpenseTracker.bean.RegisterRequest;



public interface UserService {

	ResponseEntity<JwtResponse> register(RegisterRequest request);

	ResponseEntity<JwtResponse> login(LoginRequest request);

}
