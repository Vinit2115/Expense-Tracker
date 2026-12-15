package com.vinit.Expense_Tracker.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
public class ExpenseRequest
{
    @NotBlank
    private String title;

    @NotBlank(message = "Amount is required!")
    @Positive(message = "Amount should be greater than 0!")
    private BigDecimal amount;

    @NotBlank(message = "Category id is required!")
    @Positive(message = "Category id cannot be negative or 0!")
    private Long category_id;

    private String description;
}
