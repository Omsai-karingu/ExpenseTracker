package com.ExpenseTracker.bean;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.ExpenseTracker.entity.Category;
import com.ExpenseTracker.entity.TransactionType;

import lombok.Data;


@Data
public class TransactionRequest {
	
	
	private String description;

	private TransactionType type;

	private BigDecimal amount;

	private Long categoryId;

	private LocalDate date;

	private String notes;

	private String merchant;
}
