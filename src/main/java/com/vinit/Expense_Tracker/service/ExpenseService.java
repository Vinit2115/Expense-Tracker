package com.vinit.Expense_Tracker.service;

import com.vinit.Expense_Tracker.dto.ExpenseRequest;
import com.vinit.Expense_Tracker.dto.ExpenseResponse;
import com.vinit.Expense_Tracker.exception.ExpenseNotFoundException;
import com.vinit.Expense_Tracker.model.Category;
import com.vinit.Expense_Tracker.model.Expense;
import com.vinit.Expense_Tracker.model.User;
import com.vinit.Expense_Tracker.repository.CategoryRepo;
import com.vinit.Expense_Tracker.repository.ExpenseRepo;
import com.vinit.Expense_Tracker.repository.UserRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ExpenseService
{
    private final ExpenseRepo expenseRepo;
    private final CategoryRepo categoryRepo;
    private final UserRepo userRepo;

    public ExpenseResponse addExpense(ExpenseRequest expenseRequest, Long userId)
    {
        User user= userRepo.findById(userId).orElseThrow(()-> new RuntimeException("User not found"));

        Expense expense= new Expense();
        expense.setTitle(expenseRequest.getTitle());
        expense.setAmount(expenseRequest.getAmount());
        Category category= categoryRepo.findById(expenseRequest.getCategory_id()).orElseThrow(()->new RuntimeException("No such Category"));
        expense.setCategory(category);
        expense.setUser(user);

        if(expenseRequest.getDescription()!=null)
        {
            expense.setDescription(expenseRequest.getDescription());
        }
        Expense savedExpense = expenseRepo.save(expense);
        return new ExpenseResponse(expense.getId(), expense.getTitle(),expense.getAmount(), expense.getCategory().getName(), expense.getDate(), expense.getDescription());
    }

        public List<Expense> getAllExpenses()
        {
            return expenseRepo.findAll();
        }

        public Expense getExpenseById(Long id)
        {
            return expenseRepo.findById(id).orElseThrow(() -> new ExpenseNotFoundException("Expense not found with ID: "+ id));
        }

        public Expense updateExpense(Long id,Expense expense)
        {
            Expense updatedExpense= expenseRepo.findById(id).orElseThrow(()-> new ExpenseNotFoundException("Expense does not exist with ID: "+id));
            updatedExpense.setAmount(expense.getAmount());
            updatedExpense.setTitle(expense.getTitle());
            updatedExpense.setCategory(expense.getCategory());
            updatedExpense.setDescription(expense.getDescription());
            updatedExpense.setDate(expense.getDate());
            return expenseRepo.save(updatedExpense);
        }

        public Expense customeUpdateExpense(Long id, Expense expense)
        {
            Expense customUpdatedExpense= expenseRepo.findById(id).orElseThrow(()-> new ExpenseNotFoundException("No such Expense with ID: "+ id));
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
                throw new ExpenseNotFoundException("Expense not found with ID: " + id);
            }
            expenseRepo.deleteById(id);
        }
}