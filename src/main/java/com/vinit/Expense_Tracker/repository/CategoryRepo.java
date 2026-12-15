package com.vinit.Expense_Tracker.repository;

import com.vinit.Expense_Tracker.model.Category;
import com.vinit.Expense_Tracker.model.CategoryType;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CategoryRepo extends JpaRepository<Category, Long>
{
    List<Category> findByTypeAndUserIsNullOrTypeAndUserId(CategoryType defaultType, CategoryType customType, Long userId);

    boolean existsByNameIgnoreCaseAndTypeAndUserIsNull(String name, CategoryType type);

    boolean existsByNameIgnoreCaseAndTypeAndUserId(String name, CategoryType type, Long userId);
}