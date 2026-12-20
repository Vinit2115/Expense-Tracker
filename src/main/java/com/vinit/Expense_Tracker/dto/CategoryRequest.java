package com.vinit.Expense_Tracker.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CategoryRequest
{
    @NotBlank(message = "Category name is required!")
    @Size(max = 20, message = "Title cannot exceed 20 characters")
    private String name;
}
