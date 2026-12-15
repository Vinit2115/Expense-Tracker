package com.vinit.Expense_Tracker.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class SignInResponse
{
    private String message;

    private String userName;

    private String email;

    private String token;
}