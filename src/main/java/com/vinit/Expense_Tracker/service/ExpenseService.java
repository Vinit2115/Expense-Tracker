package com.vinit.Expense_Tracker.service;

import com.vinit.Expense_Tracker.model.Expense;
import com.vinit.Expense_Tracker.repository.ExpenseRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ExpenseService
{
        private final ExpenseRepo expenseRepo;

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

        public Expense getExpenseById(Long id)
        {
            return expenseRepo.findById(id).orElseThrow(() -> new IllegalArgumentException("Expense not found with ID: "+ id));
        }

        public Expense updateExpense(Long id,Expense expense)
        {
            Expense updatedExpense= expenseRepo.findById(id).orElseThrow(()-> new IllegalArgumentException("Expense does not exist with this ID: "+id));
            updatedExpense.setAmount(expense.getAmount());
            updatedExpense.setTitle(expense.getTitle());
            updatedExpense.setCategory(expense.getCategory());
            updatedExpense.setDescription(expense.getDescription());
            updatedExpense.setDate(expense.getDate());
            return expenseRepo.save(updatedExpense);
        }

        public Expense customeUpdateExpense(Long id, Expense expense)
        {
            Expense customUpdatedExpense= expenseRepo.findById(id).orElseThrow(()-> new IllegalArgumentException("No such Expense with ID: "+ id));
            if(expense.getDescription()!=null)
            {
               customUpdatedExpense.setDescription(expense.getDescription());
            }
            if(expense.getTitle()!=null)
            {
                customUpdatedExpense.setTitle(expense.getTitle());
            }
            if(expense.getAmount()!=null)
            {
                customUpdatedExpense.setAmount(expense.getAmount());
            }
            if(expense.getDate()!=null)
            {
                customUpdatedExpense.setDate(expense.getDate());
            }
            if(expense.getCategory()!=null)
            {
                customUpdatedExpense.setCategory(expense.getCategory());
            }
            return expenseRepo.save(customUpdatedExpense);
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