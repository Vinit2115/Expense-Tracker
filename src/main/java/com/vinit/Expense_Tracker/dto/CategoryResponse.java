package com.vinit.Expense_Tracker.dto;

import com.vinit.Expense_Tracker.model.CategoryType;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class CategoryResponse
{
    private final CategoryType categoryType;
    private final String categoryName;
}