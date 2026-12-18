package com.vinit.Expense_Tracker.exception;

public class CategoryNotFoundException extends RuntimeException
{
   public CategoryNotFoundException(String message)
   {
       super(message);
   }
}