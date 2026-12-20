package com.vinit.Expense_Tracker.dto;

import jakarta.persistence.Column;
import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;

@Getter
@Setter
public class ExpensePatchRequest
{
    @Size(max = 30, message = "Title cannot exceed 30 characters")
    private String title;

    @DecimalMin(value = "0.01", message = "Amount must be greater than zero")
    private BigDecimal amount;

    @Positive(message = "Category ID must be positive")
    private Long category_id;

    @PastOrPresent(message = "Expense date cannot be in the future")
    private LocalDate date;

    @Size(max = 250, message = "Description cannot exceed 250 characters")
    private String description;
}