package com.vinit.Expense_Tracker.controller;

import com.vinit.Expense_Tracker.model.Expense;
import com.vinit.Expense_Tracker.service.ExpenseService;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class ExpenseController
{

        private final ExpenseService expenseService;

        public ExpenseController(ExpenseService expenseService)
        {
            this.expenseService = expenseService;
        }

        public Expense addExpense(Expense expense)
        {
            return expenseService.addExpense(expense);
        }

        public List<Expense> getAllExpenses()
        {
            return expenseService.getAllExpenses();
        }

        public void deleteExpense(Long id)
        {
            expenseService.deleteExpense(id);
        }
}