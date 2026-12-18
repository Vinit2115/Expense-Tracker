package com.vinit.Expense_Tracker.repository;

import com.vinit.Expense_Tracker.model.Category;
import com.vinit.Expense_Tracker.model.CategoryType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface CategoryRepo extends JpaRepository<Category, Long>
{
    List<Category> findByCategoryTypeAndUserIsNullOrCategoryTypeAndUserId(CategoryType defaultType, CategoryType customType, Long userId);

    boolean existsByNameIgnoreCaseAndCategoryTypeAndUserIsNull(String name, CategoryType type);

    boolean existsByNameIgnoreCaseAndCategoryTypeAndUserId(String name, CategoryType type, Long userId);

    @Query("SELECT c FROM Category c WHERE c.id = :categoryId AND " +
            "((c.categoryType = :defaultType AND c.user IS NULL) OR " +
            "(c.categoryType = :customType AND c.user.id = :userId))")
    Optional<Category> findAvailableCategory(
            @Param("categoryId") Long categoryId,
            @Param("defaultType") CategoryType defaultType,
            @Param("customType") CategoryType customType,
            @Param("userId") Long userId
    );

    Optional<Category> findByIdAndUser_Id(Long Id, Long userId);
}