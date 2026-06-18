package com.example.Expense.Tracker.Application.service;


import com.example.Expense.Tracker.Application.model.Expense;
import com.example.Expense.Tracker.Application.repository.ExpenseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class ExpenseService {

    @Autowired
    private ExpenseRepository expenseRepository;

    public Expense addExpense(Expense expense){
        return expenseRepository.save(expense);
    }

    public List<Expense> getAllExpenses(){
        return expenseRepository.findAll();
    }

    public List<Expense> getExpensesByCategory(Long categoryId){
        return expenseRepository.findByCategoryId(categoryId);
    }

    // Isko ExpenseService class ke andar baki methods ke neeche paste karein

    // 1. Total Expense Report Logic
    public Double getTotalExpensesReport() {
        Double total = expenseRepository.getTotalExpensesSum();
        return total != null ? total : 0.0; // Agar database khali ho toh 0.0 return karega
    }

    // 2. Category-wise Report Logic
    public List<Map<String, Object>> getCategoryWiseReport() {
        return expenseRepository.getCategoryWiseTotalExpenses();
    }

    // 3. Monthly Report Logic
    public Double getMonthlyReport(int year, int month) {
        Double total = expenseRepository.getTotalExpensesByMonth(year, month);
        return total != null ? total : 0.0;
    }

}
