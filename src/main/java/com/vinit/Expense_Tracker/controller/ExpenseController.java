package com.vinit.Expense_Tracker.controller;

import com.vinit.Expense_Tracker.dto.ExpensePatchRequest;
import com.vinit.Expense_Tracker.dto.ExpenseRequest;
import com.vinit.Expense_Tracker.dto.ExpenseResponse;
import com.vinit.Expense_Tracker.model.Expense;
import com.vinit.Expense_Tracker.service.ExpenseService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/expenses")
@RequiredArgsConstructor
public class ExpenseController
{
    private final ExpenseService expenseService;

    @PostMapping("/add")
    public ResponseEntity<ExpenseResponse> addExpense(@Valid @RequestBody ExpenseRequest expenseRequest, @AuthenticationPrincipal Jwt jwt)
    {
        Long userId= Long.valueOf(jwt.getSubject());
        ExpenseResponse expenseResponse= expenseService.addExpense(expenseRequest, userId);
        return ResponseEntity.ok(expenseResponse);
    }

    @GetMapping
    public List<ExpenseResponse> getAllExpenses(@AuthenticationPrincipal Jwt jwt)
    {
        Long userId= Long.valueOf(jwt.getSubject());
        return expenseService.getAllExpenses(userId);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ExpenseResponse> getExpenseByID(@PathVariable Long id, @AuthenticationPrincipal Jwt jwt)
    {
        Long userId= Long.valueOf(jwt.getSubject());
        ExpenseResponse expenseResponse = expenseService.getExpenseById(id, userId);
        return ResponseEntity.ok(expenseResponse);
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<ExpenseResponse> updateExpense(@PathVariable Long id, @Valid @RequestBody ExpenseRequest expenseRequest, @AuthenticationPrincipal Jwt jwt)
    {
        Long userId= Long.valueOf(jwt.getSubject());
        ExpenseResponse updatedExpenseResponse = expenseService.updateExpense(id, userId, expenseRequest);
        return ResponseEntity.ok(updatedExpenseResponse);
    }

    @PatchMapping("/specific_update/{id}")
    public ResponseEntity<ExpenseResponse> customUpdateExpense(@PathVariable Long id, @RequestBody ExpensePatchRequest expensePatchRequest, @AuthenticationPrincipal Jwt jwt)
    {
        Long userId= Long.valueOf(jwt.getSubject());
        ExpenseResponse customUpdatedExpense =expenseService.customUpdateExpense(id, userId, expensePatchRequest);
        return ResponseEntity.ok(customUpdatedExpense);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteExpense(@PathVariable Long id, @AuthenticationPrincipal Jwt jwt)
    {
        Long userId = Long.valueOf(jwt.getSubject());
        expenseService.deleteExpense(id, userId);
        return ResponseEntity.ok("Expense deleted successfully");
    }
}