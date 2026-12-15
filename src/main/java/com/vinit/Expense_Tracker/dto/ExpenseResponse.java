package com.vinit.Expense_Tracker.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.math.BigDecimal;
import java.time.LocalDate;

@Getter
@AllArgsConstructor
public class ExpenseResponse
{
    private Long id;

    private String title;

    private BigDecimal amount;

    private String category;

    private LocalDate date;

    private String description;
}
