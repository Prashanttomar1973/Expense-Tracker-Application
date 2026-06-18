package com.example.Expense.Tracker.Application.repository;

import com.example.Expense.Tracker.Application.model.Expense;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;

@Repository
public interface ExpenseRepository extends JpaRepository<Expense,Integer> {
    List<Expense> findByCategoryId(Long categoryId);

    // 1. Total Expenses ka sum nikalne ke liye
    @Query("SELECT SUM(e.amount) FROM Expense e")
    Double getTotalExpensesSum();

    // 2. Category wise total expense nikalne ke liye (Isse Group By query chalegi)
    @Query("SELECT e.category.name as categoryName, SUM(e.amount) as totalAmount FROM Expense e GROUP BY e.category.name")
    List<Map<String, Object>> getCategoryWiseTotalExpenses();

    // 3. Kisi specific Month aur Year ka total kharcha nikalne ke liye
    @Query("SELECT SUM(e.amount) FROM Expense e WHERE YEAR(e.Date) = :year AND MONTH(e.Date) = :month")
    Double getTotalExpensesByMonth(@Param("year") int year, @Param("month") int month);

}
