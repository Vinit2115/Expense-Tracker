package com.vinit.Expense_Tracker.service;

import com.vinit.Expense_Tracker.dto.CategoryRequest;
import com.vinit.Expense_Tracker.dto.CategoryResponse;
import com.vinit.Expense_Tracker.exception.CategoryAlreadyExistsException;
import com.vinit.Expense_Tracker.exception.CategoryNotFoundException;
import com.vinit.Expense_Tracker.exception.UserNotFoundException;
import com.vinit.Expense_Tracker.model.Category;
import com.vinit.Expense_Tracker.model.CategoryType;
import com.vinit.Expense_Tracker.model.User;
import com.vinit.Expense_Tracker.repository.CategoryRepo;
import com.vinit.Expense_Tracker.repository.UserRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoryService
{
    private final CategoryRepo categoryRepo;
    private final UserRepo userRepo;

    public List<CategoryResponse> getAvailableCategories(Long userId)
    {
        return categoryRepo.
                findByCategoryTypeAndUserIsNullOrCategoryTypeAndUserId(CategoryType.DEFAULT, CategoryType.CUSTOM, userId)
                .stream().
                map(category -> new CategoryResponse(category.getCategoryType(),
                        category.getName())).toList();
    }

    public void createCustomCategory(CategoryRequest categoryRequest, Long userId)
    {
        if(categoryRepo.existsByNameIgnoreCaseAndCategoryTypeAndUserIsNull(categoryRequest.getName(), CategoryType.DEFAULT))
        {
            throw new CategoryAlreadyExistsException("Category name is already a default category!");
        }

        if(categoryRepo.existsByNameIgnoreCaseAndCategoryTypeAndUserId(categoryRequest.getName(), CategoryType.CUSTOM, userId))
        {
            throw new CategoryAlreadyExistsException("Category already exists!");
        }

        Category category = new Category();
        category.setName(categoryRequest.getName());
        category.setCategoryType(CategoryType.CUSTOM);
        category.setUser(userRepo.getReferenceById(userId));

        categoryRepo.save(category);
    }

    public void updateCategoryName(Long id, Long userId, CategoryRequest categoryRequest)
    {
        Category category = categoryRepo.findByIdAndUser_Id(id, userId).orElseThrow(()-> new CategoryNotFoundException("No such category"));

        if(categoryRepo.existsByNameIgnoreCaseAndCategoryTypeAndUserIsNull(categoryRequest.getName(), CategoryType.DEFAULT))
        {
            throw new CategoryAlreadyExistsException("Can't keep same name!");
        }

        if(categoryRepo.existsByNameIgnoreCaseAndCategoryTypeAndUserId(categoryRequest.getName(), CategoryType.CUSTOM, userId))
        {
            throw new CategoryAlreadyExistsException("Can't keep same name!");
        }

        category.setName(categoryRequest.getName());
        categoryRepo.save(category);
    }

    public void deleteCustomCategory(Long id, Long userId)
    {
        Category category = categoryRepo.findByIdAndUser_Id(id, userId).orElseThrow(()-> new CategoryNotFoundException("No such category"));
        categoryRepo.delete(category);
    }
}