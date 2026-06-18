package com.example.Expense.Tracker.Application.controller;

import com.example.Expense.Tracker.Application.model.Expense;
import com.example.Expense.Tracker.Application.service.ExpenseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/expenses")
public class ExpenseController {

    @Autowired
    private ExpenseService expenseService;

    @PostMapping
    public Expense  addExpense(@RequestBody Expense expense){
        return expenseService.addExpense(expense);
    }

    @GetMapping
    public List<Expense> getAllExpenses(){
        return expenseService.getAllExpenses();
    }

    @GetMapping("/category/{categoryId}")
    public List<Expense> getExpensesByCategory(@PathVariable Long categoryId){
        return expenseService.getExpensesByCategory(categoryId);
    }

    // Isko ExpenseController class ke andar baaki endpoints ke neeche paste karein

    // 1. Total Expense dekhne ka URL
// URL: http://localhost:8080/api/expenses/reports/total
    @GetMapping("/reports/total")
    public Double getTotalExpensesReport() {
        return expenseService.getTotalExpensesReport();
    }

    // 2. Category-wise report dekhne ka URL
// URL: http://localhost:8080/api/expenses/reports/category
    @GetMapping("/reports/category")
    public List<Map<String, Object>> getCategoryWiseReport() {
        return expenseService.getCategoryWiseReport();
    }

    // 3. Monthly report dekhne ka URL (Example: ?year=2026&month=6)
// URL: http://localhost:8080/api/expenses/reports/monthly?year=2026&month=6
    @GetMapping("/reports/monthly")
    public Double getMonthlyReport(@RequestParam int year, @RequestParam int month) {
        // @RequestParam URL se query parameters (?year=2026&month=6) ko read karta hai
        return expenseService.getMonthlyReport(year, month);
    }





}
