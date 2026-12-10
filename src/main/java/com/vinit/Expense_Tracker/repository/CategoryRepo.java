package com.vinit.Expense_Tracker.repository;

import com.vinit.Expense_Tracker.model.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepo extends JpaRepository<Category, Long> {

    boolean existsByNameIgnoreCase(String name);
}
