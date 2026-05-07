package com.ExpenseTracker.bean;

import java.math.BigDecimal;

public class ChartResponse {

    private String name;
    private BigDecimal income;
    private BigDecimal expense;

    // ✅ REQUIRED CONSTRUCTOR (THIS FIXES ERROR)
    public ChartResponse(String name, BigDecimal income, BigDecimal expense) {
        this.name = name;
        this.income = income;
        this.expense = expense;
    }

    // getters
    public String getName() { return name; }
    public BigDecimal getIncome() { return income; }
    public BigDecimal getExpense() { return expense; }
}