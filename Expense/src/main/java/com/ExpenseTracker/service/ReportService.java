package com.ExpenseTracker.service;

import java.util.List;

import org.springframework.security.core.Authentication;

import com.ExpenseTracker.bean.ChartResponse;

public interface ReportService {
	
	 List<ChartResponse> getWeeklyReport(Authentication authentication);

	 List<ChartResponse> getMonthlyReport(Authentication authentication);

	 List<ChartResponse> getYearlyReport(Authentication authentication);
	
}
