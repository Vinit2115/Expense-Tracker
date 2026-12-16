package com.vinit.Expense_Tracker.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.math.BigDecimal;
import java.time.LocalDate;

@Getter
@AllArgsConstructor
public class ExpenseResponse
{
    private final Long id;

    private final String title;

    private final BigDecimal amount;

    private final String category;

    private final LocalDate date;

    private final String description;
}
