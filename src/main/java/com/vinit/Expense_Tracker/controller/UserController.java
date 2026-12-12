package com.vinit.Expense_Tracker.controller;


import com.vinit.Expense_Tracker.model.User;
import com.vinit.Expense_Tracker.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
public class UserController
{
        private final UserService userService;

        @GetMapping
        public List<User> getAllUsers()
        {
            return userService.getAllUsers();
        }
}