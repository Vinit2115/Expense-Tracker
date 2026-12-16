package com.vinit.Expense_Tracker.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class SignInResponse
{
    private final String message;

    private final String userName;

    private final String email;

    private final String token;
}