package com.vinit.Expense_Tracker.controller;

import com.vinit.Expense_Tracker.model.Expense;
import com.vinit.Expense_Tracker.service.ExpenseService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/expenses")
@RequiredArgsConstructor
public class ExpenseController
{
    private final ExpenseService expenseService;

    @PostMapping("/add")
    public ResponseEntity<Expense> addExpense(@RequestBody Expense expense)
    {
        Expense savedExpense= expenseService.addExpense(expense);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedExpense);
    }

    @GetMapping
    public List<Expense> getAllExpenses()
    {
        return expenseService.getAllExpenses();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Expense> getExpenseByID(@PathVariable Long id) {
        Expense getExpenseById = expenseService.getExpenseById(id);
        return ResponseEntity.ok(getExpenseById);
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<Expense> updateExpense(@PathVariable Long id, @RequestBody Expense expense)
    {
        Expense updatedExpense = expenseService.updateExpense(id, expense);
        return ResponseEntity.ok(updatedExpense);
    }

    @PatchMapping("/specific_update/{id}")
    public ResponseEntity<Expense> customUpdateExpense(@PathVariable Long id, @RequestBody Expense expense)
    {
        Expense customUpdatedExpense =expenseService.customeUpdateExpense(id, expense);
        return ResponseEntity.ok(customUpdatedExpense);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteExpense(@PathVariable Long id)
    {
        expenseService.deleteExpense(id);
        return ResponseEntity.ok("Expense deleted successfully");
    }
}