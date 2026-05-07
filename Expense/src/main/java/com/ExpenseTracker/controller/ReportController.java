package com.ExpenseTracker.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import com.ExpenseTracker.bean.ChartResponse;
import com.ExpenseTracker.service.ReportService;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*") // optional (for frontend)
public class ReportController {

    @Autowired
    private ReportService reportService;

    @GetMapping("/weekly")
    public List<ChartResponse> getWeekly(Authentication authentication) {
        return reportService.getWeeklyReport(authentication);
    }

    @GetMapping("/monthly")
    public List<ChartResponse> getMonthly(Authentication authentication) {
        return reportService.getMonthlyReport(authentication);
    }

    @GetMapping("/yearly")
    public List<ChartResponse> getYearly(Authentication authentication) {
    	System.out.println("🔥 YEARLY API HIT");
        return reportService.getYearlyReport(authentication);
    }
}