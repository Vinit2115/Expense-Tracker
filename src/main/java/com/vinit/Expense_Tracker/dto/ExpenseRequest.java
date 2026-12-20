package com.vinit.Expense_Tracker.dto;

import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;

@Getter
@Setter
public class ExpenseRequest
{
    @NotBlank
    @Size(max = 30, message = "Title cannot exceed 30 characters")
    private String title;

    @NotNull(message = "Amount is required!")
    @Positive(message = "Amount should be greater than 0!")
    private BigDecimal amount;

    @NotNull(message = "Category id is required!")
    @Positive(message = "Category id cannot be negative or 0!")
    private Long category_id;

    @PastOrPresent(message = "Expense date cannot be in the future")
    private LocalDate date;

    @Size(max = 250, message = "Description cannot exceed contain 250 characters")
    private String description;
}