package com.ExpenseTracker.service;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;

import com.ExpenseTracker.bean.TransactionRequest;
import com.ExpenseTracker.entity.Transaction;

public interface TransactionService {

	ResponseEntity<?> addTransaction(TransactionRequest request);

	ResponseEntity<?> getAllTransaction();

	ResponseEntity<Transaction> getById(Long id);
	
	ResponseEntity<?> getDashboardSummary(Authentication authentication);

}
