package com.ExpenseTracker.bean;

import lombok.Data;

@Data
public class RegisterRequest {

	private String name;
	private String email;
	private String password;
}
