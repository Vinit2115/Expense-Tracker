package com.vinit.Expense_Tracker.dto;

import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;

@Getter
@Setter
public class ExpensePatchRequest
{
    private String title;

    private BigDecimal amount;

    private Long category_id;

    private LocalDate date;

    private String description;
}