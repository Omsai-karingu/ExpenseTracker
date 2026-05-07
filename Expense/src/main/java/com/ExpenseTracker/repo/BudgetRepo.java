package com.ExpenseTracker.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ExpenseTracker.entity.Budget;

public interface BudgetRepo extends JpaRepository<Budget, Long>{

}
