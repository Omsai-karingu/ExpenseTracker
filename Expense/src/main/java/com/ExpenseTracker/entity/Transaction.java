package com.ExpenseTracker.entity;

import java.math.BigDecimal;
import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Data
public class Transaction {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "user_id",nullable = false)
	private User user;
	
	@Enumerated(EnumType.STRING)
	@Column(name = "type")
	private TransactionType type;
	
	@ManyToOne(fetch =FetchType.LAZY)
	@JoinColumn(name="category_id",nullable = false)
	private Category category;
	
	@Column(nullable = false)
	private String description;
	
	private String merchant;
	
	@Column(nullable = false, precision = 10, scale = 2)
	private BigDecimal amount;
	
	private LocalDate date;
	
	private String notes;
	
}
