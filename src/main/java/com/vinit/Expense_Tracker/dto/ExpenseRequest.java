package com.vinit.Expense_Tracker.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;

@Getter
@Setter
public class ExpenseRequest
{
    @NotBlank
    private String title;

    @NotNull(message = "Amount is required!")
    @Positive(message = "Amount should be greater than 0!")
    private BigDecimal amount;

    @NotNull(message = "Category id is required!")
    @Positive(message = "Category id cannot be negative or 0!")
    private Long category_id;

    private LocalDate date;

    private String description;
}