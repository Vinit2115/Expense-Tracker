package com.vinit.Expense_Tracker.repository;

import com.vinit.Expense_Tracker.model.Expense;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ExpenseRepo extends JpaRepository<Expense, Long> {
}
