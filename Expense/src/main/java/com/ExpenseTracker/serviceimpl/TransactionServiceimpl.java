package com.ExpenseTracker.serviceimpl;



import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import com.ExpenseTracker.bean.JwtResponse;
import com.ExpenseTracker.bean.TransactionRequest;
import com.ExpenseTracker.entity.Category;
import com.ExpenseTracker.entity.Transaction;
import com.ExpenseTracker.entity.User;
import com.ExpenseTracker.repo.CategoryRepo;
import com.ExpenseTracker.repo.TransactionRepo;
import com.ExpenseTracker.repo.UserRepo;
import com.ExpenseTracker.service.TransactionService;

@Service
public class TransactionServiceimpl implements TransactionService{

	@Autowired
	UserRepo repo;
	
	@Autowired
	CategoryRepo catrepo;
	
	@Autowired
	TransactionRepo transactionrepo;
	
	@Override
	public ResponseEntity<?> addTransaction(TransactionRequest request) {
		
		
		String email = SecurityContextHolder
	            .getContext()
	            .getAuthentication()
	            .getName();
		
		User user = repo.findByEmail(email).orElseThrow(()-> new RuntimeException("User Not Found"));
		
//		Category cat = catrepo.findByIdAndUser(request.getCategoryId(),user).orElseThrow(()-> new RuntimeException("Category Not Found"));
		
		Transaction transaction = new Transaction();
		transaction.setUser(user);
		transaction.setType(request.getType());
		transaction.setAmount(request.getAmount());
		transaction.setDescription(request.getDescription());
		transaction.setNotes(request.getNotes());
		transaction.setDate(request.getDate());
		
		transaction.setMerchant(request.getMerchant());
		Category cat = catrepo.findByIdAndUser(request.getCategoryId(),user).orElseThrow(()-> new RuntimeException("Category Not Found"));
		transaction.setCategory(cat);
		
		transactionrepo.save(transaction);	
		
		return ResponseEntity.ok().body(new JwtResponse("Transaction Added Successfully",201,"Success"));
		
	}

	@Override
	public ResponseEntity<?> getAllTransaction() {
		
		String email = SecurityContextHolder.getContext().getAuthentication().getName();
		
		List<Transaction> transaction = transactionrepo.findByUserEmail(email);
		
		return ResponseEntity.ok(transaction);
	}

	@Override
	public ResponseEntity<Transaction> getById(Long id) {
		
		return transactionrepo.findById(id).map(Transaction -> ResponseEntity.ok(Transaction))
				.orElse(ResponseEntity.notFound().build());
	}
	
	@Override
	public ResponseEntity<?> getDashboardSummary(Authentication authentication) {

	    String email = authentication.getName();

	    User user = repo.findByEmail(email)
	            .orElseThrow(() -> new RuntimeException("User not found"));

	    // ✅ TOTALS
	    BigDecimal income = transactionrepo.getTotalIncome(user.getId());
	    BigDecimal expense = transactionrepo.getTotalExpense(user.getId());

	    if (income == null) income = BigDecimal.ZERO;
	    if (expense == null) expense = BigDecimal.ZERO;

	    // ✅ CATEGORY-WISE DATA (IMPORTANT 🔥)
	    List<Map<String, Object>> categories = transactionrepo.getCategorySummary(user.getId());

	    // null safety
	    if (categories == null) categories = new ArrayList<>();

	    // ✅ FINAL RESPONSE
	    Map<String, Object> response = new HashMap<>();

	    response.put("totalIncome", income);
	    response.put("totalExpense", expense);
	    response.put("balance", income.subtract(expense));

	    response.put("categories", categories); // 🔥 THIS IS USED IN FRONTEND

	    return ResponseEntity.ok(response);
	}
}
