package com.ExpenseTracker.serviceimpl;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import com.ExpenseTracker.bean.ChartResponse;
import com.ExpenseTracker.entity.User;
import com.ExpenseTracker.repo.TransactionRepo;
import com.ExpenseTracker.repo.UserRepo;
import com.ExpenseTracker.service.ReportService;

@Service
public class ReportServiceimpl implements ReportService {

    @Autowired
    private TransactionRepo transactionRepo;

    @Autowired
    private UserRepo repo;

    private Long getUserId(Authentication authentication) {

        String email = authentication.getName();

        User user = repo.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        return user.getId();
    }

    @Override
    public List<ChartResponse> getWeeklyReport(Authentication authentication) {
        return transactionRepo.getWeeklyChart(getUserId(authentication));
    }

    @Override
    public List<ChartResponse> getMonthlyReport(Authentication authentication) {
        return transactionRepo.getMonthlyChart(getUserId(authentication));
    }

    @Override
    public List<ChartResponse> getYearlyReport(Authentication authentication) {

        List<Object[]> result =
            transactionRepo.getYearlyChartRaw(getUserId(authentication));

        return result.stream()
            .map(r -> new ChartResponse(
                "Year " + r[0],   // ✅ move CONCAT here
                new BigDecimal(r[1].toString()),
                new BigDecimal(r[2].toString())
            ))
            .toList();
    }
}