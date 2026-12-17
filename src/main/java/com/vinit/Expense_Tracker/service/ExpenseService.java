package com.vinit.Expense_Tracker.service;

import com.vinit.Expense_Tracker.dto.ExpensePatchRequest;
import com.vinit.Expense_Tracker.dto.ExpenseRequest;
import com.vinit.Expense_Tracker.dto.ExpenseResponse;
import com.vinit.Expense_Tracker.exception.ExpenseNotFoundException;
import com.vinit.Expense_Tracker.model.Category;
import com.vinit.Expense_Tracker.model.CategoryType;
import com.vinit.Expense_Tracker.model.Expense;
import com.vinit.Expense_Tracker.model.User;
import com.vinit.Expense_Tracker.repository.CategoryRepo;
import com.vinit.Expense_Tracker.repository.ExpenseRepo;
import com.vinit.Expense_Tracker.repository.UserRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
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
        expense.setDate(LocalDate.now());
        expense.setUser(user);

        if(expenseRequest.getDescription()!=null)
        {
            expense.setDescription(expenseRequest.getDescription());
        }
        expenseRepo.save(expense);
        return new ExpenseResponse(expense.getId(), expense.getTitle(),expense.getAmount(), expense.getCategory().getName(), expense.getDate(), expense.getDescription());
    }

    public List<ExpenseResponse> getAllExpenses(Long userId)
    {
        List<Expense> expenses=expenseRepo.findAllByUser_Id(userId);

        return expenses.stream().
                map(expense-> new ExpenseResponse(
                        expense.getId(),
                        expense.getTitle(),
                        expense.getAmount(),
                        expense.getCategory().getName(),
                        expense.getDate(),
                        expense.getDescription()
                )).toList();
    }

    public ExpenseResponse getExpenseById(Long id, Long userId)
    {
        Expense expense = expenseRepo.findByIdAndUser_Id(id, userId).
                orElseThrow(() -> new ExpenseNotFoundException("Expense not found with ID: "+ id));

        return new ExpenseResponse(
                        expense.getId(),
                        expense.getTitle(),
                        expense.getAmount(),
                        expense.getCategory().getName(),
                        expense.getDate(),
                        expense.getDescription());
    }

    public ExpenseResponse updateExpense(Long id,Long userId, ExpenseRequest expenseRequest)
    {
        Expense updatedExpense= expenseRepo.findByIdAndUser_Id(id, userId).orElseThrow(()-> new ExpenseNotFoundException("Expense does not exist with ID: "+id));
        updatedExpense.setAmount(expenseRequest.getAmount());
        updatedExpense.setTitle(expenseRequest.getTitle());
        Category category = categoryRepo.findAvailableCategory(updatedExpense.getId(),
                CategoryType.DEFAULT,
                CategoryType.DEFAULT,
                userId).orElseThrow(()->new RuntimeException("No such category"));
        updatedExpense.setCategory(category);
        updatedExpense.setDescription(expenseRequest.getDescription());
        updatedExpense.setDate(expenseRequest.getDate());
        Expense expense = expenseRepo.save(updatedExpense);

        return new ExpenseResponse(
                expense.getId(),
                expense.getTitle(),
                expense.getAmount(),
                expense.getCategory().getName(),
                expense.getDate(),
                expense.getDescription());
    }

    public ExpenseResponse customUpdateExpense(Long id, Long userId, ExpensePatchRequest expensePatchRequest)
    {
        Expense customUpdatedExpense= expenseRepo.findByIdAndUser_Id(id, userId).orElseThrow(()-> new ExpenseNotFoundException("No such Expense with ID: "+ id));

        if(expensePatchRequest.getDescription()!=null)
        {
            customUpdatedExpense.setDescription(expensePatchRequest.getDescription());
        }
        if(expensePatchRequest.getTitle()!=null)
        {
            customUpdatedExpense.setTitle(expensePatchRequest.getTitle());
        }
        if(expensePatchRequest.getAmount()!=null)
        {
            customUpdatedExpense.setAmount(expensePatchRequest.getAmount());
        }
        if(expensePatchRequest.getDate()!=null)
        {
            customUpdatedExpense.setDate(expensePatchRequest.getDate());
        }
        if(expensePatchRequest.getCategory_id()!=null)
        {
            Category category = categoryRepo.findAvailableCategory(
                    expensePatchRequest.getCategory_id(),
                    CategoryType.DEFAULT, CategoryType.CUSTOM,
                    userId).orElseThrow(()-> new RuntimeException("No such category"));

            customUpdatedExpense.setCategory(category);
        }

        Expense expense=expenseRepo.save(customUpdatedExpense);

        return new ExpenseResponse(
                expense.getId(),
                expense.getTitle(),
                expense.getAmount(),
                expense.getCategory().getName(),
                expense.getDate(),
                expense.getDescription());
    }

    public void deleteExpense(Long id, Long userId)
    {
        Expense expense=expenseRepo.findByIdAndUser_Id(id, userId).orElseThrow(()-> new ExpenseNotFoundException("No such expense found with ID: "+ id));

        expenseRepo.delete(expense);
    }
}