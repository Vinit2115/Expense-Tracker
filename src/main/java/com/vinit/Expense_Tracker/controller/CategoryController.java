package com.vinit.Expense_Tracker.controller;

import com.vinit.Expense_Tracker.model.Category;
import com.vinit.Expense_Tracker.service.CategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class CategoryController
{
        private final CategoryService categoryService;

        public List<Category> getAllCategories()
        {
            return categoryService.getAllCategories();
        }

        public Category addCategory(Category category)
        {
            return categoryService.addCategory(category);
        }
}