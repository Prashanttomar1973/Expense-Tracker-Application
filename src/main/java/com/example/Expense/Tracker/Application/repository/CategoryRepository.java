package com.example.Expense.Tracker.Application.repository;

import com.example.Expense.Tracker.Application.model.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CategoryRepository extends JpaRepository<Category,Integer> {
}
