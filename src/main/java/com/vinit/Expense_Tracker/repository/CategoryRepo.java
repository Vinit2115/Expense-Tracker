package com.vinit.Expense_Tracker.repository;

import com.vinit.Expense_Tracker.model.Category;
import com.vinit.Expense_Tracker.model.CategoryType;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CategoryRepo extends JpaRepository<Category, Long>
{
    List<Category> findByCategoryTypeAndUserIsNullOrCategoryTypeAndUserId(CategoryType defaultType, CategoryType customType, Long userId);

    boolean existsByNameIgnoreCaseAndCategoryTypeAndUserIsNull(String name, CategoryType type);

    boolean existsByNameIgnoreCaseAndCategoryTypeAndUserId(String name, CategoryType type, Long userId);
}