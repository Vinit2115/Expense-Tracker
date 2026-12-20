package com.vinit.Expense_Tracker.exception;

public class InvalidExpenseException extends RuntimeException
{
    public InvalidExpenseException(String message)
    {
        super(message);
    }
}