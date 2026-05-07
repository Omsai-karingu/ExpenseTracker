package com.ExpenseTracker.repo;
import java.util.Map;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.ExpenseTracker.bean.ChartResponse;
import com.ExpenseTracker.entity.Transaction;

public interface TransactionRepo extends JpaRepository<Transaction, Long> {

    // ✅ Get all transactions by user email
    @Query("SELECT t FROM Transaction t WHERE t.user.email = :email")
    List<Transaction> findByUserEmail(@Param("email") String email);


    // ✅ Total expense between dates
    @Query("""
        SELECT COALESCE(SUM(t.amount), 0)
        FROM Transaction t
        WHERE t.user.id = :userId
        AND t.type = com.ExpenseTracker.entity.TransactionType.EXPENSE
        AND t.date BETWEEN :startDate AND :endDate
    """)
    BigDecimal getTotalExpenseBetweenDates(
            @Param("userId") Long userId,
            @Param("startDate") LocalDate startDate,
            @Param("endDate") LocalDate endDate
    );


    // ✅ Total income
    @Query("""
        SELECT COALESCE(SUM(t.amount), 0)
        FROM Transaction t
        WHERE t.user.id = :userId
        AND t.type = com.ExpenseTracker.entity.TransactionType.INCOME
    """)
    BigDecimal getTotalIncome(@Param("userId") Long userId);


    // ✅ Total expense (FIXED TYPE)
    @Query("""
        SELECT COALESCE(SUM(t.amount), 0)
        FROM Transaction t
        WHERE t.user.id = :userId
        AND t.type = com.ExpenseTracker.entity.TransactionType.EXPENSE
    """)
    BigDecimal getTotalExpense(@Param("userId") Long userId);


    // ✅ Debug (optional)
    @Query("SELECT t.type, t.amount FROM Transaction t WHERE t.user.id = :userId")
    List<Object[]> debugData(@Param("userId") Long userId);
    
    @Query("""
            SELECT new com.ExpenseTracker.bean.ChartResponse(
                CONCAT('W', WEEK(t.date)),
                COALESCE(SUM(CASE 
                    WHEN t.type = com.ExpenseTracker.entity.TransactionType.INCOME 
                    THEN t.amount ELSE 0 END), 0),
                COALESCE(SUM(CASE 
                    WHEN t.type = com.ExpenseTracker.entity.TransactionType.EXPENSE 
                    THEN t.amount ELSE 0 END), 0)
            )
            FROM Transaction t
            WHERE t.user.id = :userId
            GROUP BY YEAR(t.date), WEEK(t.date), CONCAT('W', WEEK(t.date))
            ORDER BY YEAR(t.date), WEEK(t.date)
        """)
        List<ChartResponse> getWeeklyChart(@Param("userId") Long userId);


        // ================================
        // ✅ MONTHLY CHART (FIXED)
        // ================================
    @Query("""
    	    SELECT new com.ExpenseTracker.bean.ChartResponse(
    	        MONTHNAME(t.date),
    	        COALESCE(SUM(CASE 
    	            WHEN t.type = com.ExpenseTracker.entity.TransactionType.INCOME 
    	            THEN t.amount ELSE 0 END), 0),
    	        COALESCE(SUM(CASE 
    	            WHEN t.type = com.ExpenseTracker.entity.TransactionType.EXPENSE 
    	            THEN t.amount ELSE 0 END), 0)
    	    )
    	    FROM Transaction t
    	    WHERE t.user.id = :userId
    	    GROUP BY YEAR(t.date), MONTH(t.date), MONTHNAME(t.date)
    	    ORDER BY YEAR(t.date), MONTH(t.date)
    	""")
        List<ChartResponse> getMonthlyChart(@Param("userId") Long userId);


        // ================================
        // ✅ YEARLY CHART (ALREADY SAFE)
        // ================================
        @Query(value = """
        	    SELECT 
        	        YEAR(t.date) as yr,
        	        SUM(CASE WHEN t.type = 'INCOME' THEN t.amount ELSE 0 END) as income,
        	        SUM(CASE WHEN t.type = 'EXPENSE' THEN t.amount ELSE 0 END) as expense
        	    FROM transaction t
        	    WHERE t.user_id = :userId
        	    GROUP BY YEAR(t.date)
        	    ORDER BY YEAR(t.date)
        	""", nativeQuery = true)
        	List<Object[]> getYearlyChartRaw(Long userId);
        
        @Query("""
        		SELECT new map(
        		    c.name as name,
        		    c.type as type,
        		    COALESCE(SUM(
        		        CASE WHEN t.type = 'INCOME' THEN t.amount ELSE 0 END
        		    ), 0) as income,
        		    COALESCE(SUM(
        		        CASE WHEN t.type = 'EXPENSE' THEN t.amount ELSE 0 END
        		    ), 0) as expense
        		)
        		FROM Transaction t
        		JOIN t.category c
        		WHERE t.user.id = :userId
        		GROUP BY c.name, c.type
        		""")
        		List<Map<String, Object>> getCategorySummary(@Param("userId") Long userId);
    
}