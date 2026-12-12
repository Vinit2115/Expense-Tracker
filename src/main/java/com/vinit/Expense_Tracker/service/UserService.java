package com.vinit.Expense_Tracker.service;

import com.vinit.Expense_Tracker.model.User;
import com.vinit.Expense_Tracker.repository.UserRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService
{
        private final UserRepo userRepo;

        public List<User> getAllUsers()
        {
            return userRepo.findAll();
        }
}