package com.vinit.Expense_Tracker.exception;

public class CategoryAlreadyExistsException extends RuntimeException
{
    public CategoryAlreadyExistsException(String message)
    {
        super(message);
    }
}
