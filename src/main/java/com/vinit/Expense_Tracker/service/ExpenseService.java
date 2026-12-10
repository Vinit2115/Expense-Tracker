package com.vinit.Expense_Tracker.service;

import com.vinit.Expense_Tracker.model.Expense;
import com.vinit.Expense_Tracker.repository.ExpenseRepo;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ExpenseService
{
        private final ExpenseRepo expenseRepo;

        public ExpenseService(ExpenseRepo expenseRepo)
        {
            this.expenseRepo = expenseRepo;
        }

        public Expense addExpense(Expense expense)
        {
            if (expense.getAmount() == null || expense.getAmount().signum() <= 0)
            {
                throw new IllegalArgumentException("Expense amount must be greater than zero");
            }
            return expenseRepo.save(expense);
        }

        public List<Expense> getAllExpenses()
        {
            return expenseRepo.findAll();
        }

        public void deleteExpense(Long id)
        {
            if (!expenseRepo.existsById(id))
            {
                throw new IllegalArgumentException("Expense not found with ID: " + id);
            }
            expenseRepo.deleteById(id);
        }
}
