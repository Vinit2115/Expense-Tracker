package com.vinit.Expense_Tracker.repository;

import com.vinit.Expense_Tracker.model.Expense;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ExpenseRepo extends JpaRepository<Expense, Long>
{
    List<Expense> findAllByUser_Id(Long userId);

    Optional<Expense> findByIdAndUser_Id(Long expenseId, Long userId);

    Boolean existsByIdAndUser_Id(Long expenseId, Long userId);
}