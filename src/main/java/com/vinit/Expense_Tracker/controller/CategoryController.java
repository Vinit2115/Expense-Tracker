package com.vinit.Expense_Tracker.controller;

import com.vinit.Expense_Tracker.dto.CategoryRequest;
import com.vinit.Expense_Tracker.dto.CategoryResponse;
import com.vinit.Expense_Tracker.model.Category;
import com.vinit.Expense_Tracker.service.CategoryService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/categories")
public class CategoryController
{
    private final CategoryService categoryService;

    @GetMapping
    public List<CategoryResponse> getAvailableCategories(@AuthenticationPrincipal Jwt jwt)
    {
        Long userId= Long.parseLong(jwt.getSubject());
        return categoryService.getAvailableCategories(userId);
    }


    @PostMapping("/newCategory")
    public String createCustomCategory(@Valid @RequestBody CategoryRequest categoryRequest, @AuthenticationPrincipal Jwt jwt)
    {
        Long userId = Long.valueOf(jwt.getSubject());
        categoryService.createCustomCategory(categoryRequest, userId);
        return "Category created successfully!";
    }

    @PatchMapping("/changeName/{id}")
    public String updateCategoryName(@Valid @RequestBody CategoryRequest categoryRequest, @PathVariable Long id, @AuthenticationPrincipal Jwt jwt)
    {
        Long userId = Long.valueOf(jwt.getSubject());
        categoryService.updateCategoryName(id, userId, categoryRequest);
        return "Name updated successfully";
    }

    @DeleteMapping("/delete/{id}")
    public String deleteCustomCategory(@PathVariable Long id,@AuthenticationPrincipal Jwt jwt)
    {
        Long userId = Long.valueOf(jwt.getSubject());
        categoryService.deleteCustomCategory(id, userId);
        return "Deleted Successfully";
    }
}