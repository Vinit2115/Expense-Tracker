package com.vinit.Expense_Tracker.service;

import com.vinit.Expense_Tracker.model.Category;
import com.vinit.Expense_Tracker.repository.CategoryRepo;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoryService {

    CategoryRepo categoryRepo;

    public CategoryService(CategoryRepo categoryRepo)
    {
        this.categoryRepo=categoryRepo;
    }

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
