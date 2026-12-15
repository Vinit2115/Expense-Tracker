package com.vinit.Expense_Tracker.service;

import com.vinit.Expense_Tracker.dto.CategoryRequest;
import com.vinit.Expense_Tracker.exception.CategoryAlreadyExistsException;
import com.vinit.Expense_Tracker.model.Category;
import com.vinit.Expense_Tracker.model.CategoryType;
import com.vinit.Expense_Tracker.model.User;
import com.vinit.Expense_Tracker.repository.CategoryRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoryService
{
    CategoryRepo categoryRepo;

    public List<Category> getAvailableCategories(Long userId)
    {
        return categoryRepo.findByTypeAndUserIsNullOrTypeAndUserId(CategoryType.DEFAULT, CategoryType.CUSTOM, userId);
    }

    public Category createCustomCategory(CategoryRequest categoryRequest, User user)
    {
        if(categoryRepo.existsByNameIgnoreCaseAndTypeAndUserIsNull(categoryRequest.getName(), CategoryType.DEFAULT))
        {
            throw new CategoryAlreadyExistsException("Category name is already a default category!");
        }

        if(categoryRepo.existsByNameIgnoreCaseAndTypeAndUserId(categoryRequest.getName(), CategoryType.CUSTOM, user.getId()))
        {
            throw new CategoryAlreadyExistsException("Category already exists!");
        }

        Category category = new Category();
        category.setName(categoryRequest.getName());
        category.setCategoryType(CategoryType.CUSTOM);
        category.setUser(user);

        return categoryRepo.save(category);
    }
}