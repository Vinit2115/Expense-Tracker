package com.vinit.Expense_Tracker.controller;

import com.vinit.Expense_Tracker.model.Category;
import com.vinit.Expense_Tracker.service.CategoryService;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class CategoryController
{

    CategoryService categoryService;

    public CategoryController(CategoryService categoryService)
    {
        this.categoryService= categoryService;
    }

    public List<Category> getAllCategories()
    {
        return categoryService.getAllCategories();
    }

    public Category addCategory(Category category)
    {
       return categoryService.addCategory(category);
    }
}
