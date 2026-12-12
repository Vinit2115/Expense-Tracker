package com.vinit.Expense_Tracker.service;

import com.vinit.Expense_Tracker.model.Category;
import com.vinit.Expense_Tracker.repository.CategoryRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoryService
{
    CategoryRepo categoryRepo;

    public List<Category> getAllCategories()
    {
        return categoryRepo.findAll();
    }

    public Category addCategory(Category category)
    {
        String name=category.getName().trim();

        if(name.isEmpty())
        {
           throw new IllegalArgumentException("Category name cannot be empty!");
        }

        if(categoryRepo.existsByNameIgnoreCase(name))
        {
            throw new IllegalArgumentException("Category already exists!");
        }

        category.setName(name);
        return categoryRepo.save(category);
    }
}