package com.ExpenseTracker.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ExpenseTracker.bean.TransactionRequest;
import com.ExpenseTracker.entity.Transaction;
import com.ExpenseTracker.service.TransactionService;

@RestController
@RequestMapping("/api")
public class TransactionController {

	@Autowired
	private TransactionService service;
	
	@PostMapping("/addTransaction")
	public ResponseEntity<?> addTransaction(@RequestBody TransactionRequest request){
		return service.addTransaction(request);
	}
	
	@GetMapping("/getAllTransaction")
	public ResponseEntity<?> getAllTransaction(){
		return service.getAllTransaction();
	}
	
	@GetMapping("/getTransactionById/{id}")
	public ResponseEntity<Transaction> getById(@PathVariable Long id){
		return service.getById(id);
	}
	
	 @GetMapping("/dashboard")
   public ResponseEntity<?> getDashboard(Authentication authentication) {
       return service.getDashboardSummary(authentication);
   }
}
