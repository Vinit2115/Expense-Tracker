package com.vinit.Expense_Tracker.dto;

import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class SignInResponse
{
    private final String message;

    private final String userName;

    private final String email;

    @JsonIgnore
    private final String token;
}